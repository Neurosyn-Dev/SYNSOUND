# 🎧 SYNSOUND
## INFRASONIC AUDIO INTELLIGENCE SUITE

**Hear More. See More. Know More.**

[![Android](https://img.shields.io/badge/Platform-Android-3DDC84.svg?logo=android&logoColor=white)](https://www.android.com/)
[![Kotlin](https://img.shields.io/badge/Android%20Language-Kotlin%202.0-7F52FF.svg?logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![Target SDK](https://img.shields.io/badge/Target%20SDK-35%20(Android%2015)-blue.svg)](https://developer.android.com/)
[![PWA](https://img.shields.io/badge/Web-PWA-5A0FC8.svg?logo=pwa&logoColor=white)](https://web.dev/progressive-web-apps/)
[![Base44](https://img.shields.io/badge/Built%20With-Base44-111111.svg)](https://base44.com/)
[![Web Audio](https://img.shields.io/badge/Audio-Web%20Audio%20API-orange.svg)](https://developer.mozilla.org/en-US/docs/Web/API/Web_Audio_API)
[![AudioWorklet](https://img.shields.io/badge/Real--Time-AudioWorklet-yellow.svg)](https://developer.mozilla.org/en-US/docs/Web/API/AudioWorklet)
**F-Droid:** [v1.0.7 metadata MR !63655 merged](https://gitlab.com/fdroid/fdroiddata/-/merge_requests/63655) · screenshots still pending
[![Build](https://github.com/Neurosyn-Dev/SYNSOUND/actions/workflows/build.yml/badge.svg)](https://github.com/Neurosyn-Dev/SYNSOUND/actions/workflows/build.yml)
[![License](https://img.shields.io/badge/License-MIT-green.svg)](LICENSE)

SYNSOUND is a hosted web/PWA acoustic-analysis application paired with an Android WebView client and Kotlin integration layer. The hosted web application provides the main interface and most audio-processing workflows; the Android package adds a secure native shell and a limited set of Android-specific capabilities.

**Important scope distinction:** this repository contains the native Android wrapper, not a fully native implementation of every DSP, mastering, speech, visualization, or forensic workflow described in the hosted platform. The current Android wrapper source is **1.0.7 (versionCode 7)**. This source adds a trusted-origin, chunked native download path for Blob-based exports from the hosted app while retaining ordinary HTTPS downloads. The hosted service remains `https://synsound-beta.base44.app`; the Base44 application itself is maintained separately. A signed GitHub Release and physical-device verification of recording exports have not yet been confirmed for this source revision.

---

# Table of Contents

- [What Is SYNSOUND?](#what-is-synsound)
- [Core Capabilities](#core-capabilities)
- [Architecture](#architecture)
- [Persistent Audio Architecture](#persistent-audio-architecture)
- [Audio Session & Device Management](#audio-session--device-management)
- [Audio Format Normalization](#audio-format-normalization)
- [Buffer Management](#buffer-management)
- [Priority Processing](#priority-processing)
- [Pipeline Isolation](#pipeline-isolation)
- [Modular Audio Graph](#modular-audio-graph)
- [DSP Pipeline](#dsp-pipeline)
- [Parametric EQ](#parametric-eq)
- [Dynamic EQ](#dynamic-eq)
- [Graphic EQ](#graphic-eq)
- [Frequency Targeting](#frequency-targeting)
- [Mastering](#mastering)
- [Speech Enhancement & Forensic Audio](#speech-enhancement--forensic-audio)
- [AI Speech Recovery Engine](#ai-speech-recovery-engine)
- [AI Learning & Adaptation](#ai-learning--adaptation)
- [Acoustic Analysis](#acoustic-analysis)
- [Infrasonic & Ultrasonic Analysis](#infrasonic--ultrasonic-analysis)
- [Acoustic Event Detection](#acoustic-event-detection)
- [SYN-ENGINE](#syn-engine)
- [Speech Engine Manager](#speech-engine-manager)
- [Live Transcription](#live-transcription)
- [Transcription Context & Vocabulary](#transcription-context--vocabulary)
- [Speech Models](#speech-models)
- [Recording](#recording)
- [Import & Playback](#import--playback)
- [Monitoring Dashboard](#monitoring-dashboard)
- [Workspaces](#workspaces)
- [Presets](#presets)
- [Projects](#projects)
- [Global Search](#global-search)
- [Diagnostics & Developer Tools](#diagnostics--developer-tools)
- [Android Application](#android-application)
- [Android WebView](#android-webview)
- [Security & Privacy](#security--privacy)
- [Accessibility](#accessibility)
- [Technology Stack](#technology-stack)
- [Project Specifications](#project-specifications)
- [Project Structure](#project-structure)
- [Getting Started](#getting-started)
- [Development Philosophy](#development-philosophy)
- [Reliability & Regression Requirements](#reliability--regression-requirements)
- [Performance](#performance)
- [Development Status](#development-status)
- [Roadmap](#roadmap)
- [Links](#links)
- [License](#license)

---

# What Is SYNSOUND?

SYNSOUND turns incoming sound into information through four primary goals:

**Capture → Analysis → Enhancement → Understanding**

Unlike a conventional audio editor, SYNSOUND is designed around continuous live processing. Recording, monitoring, DSP, visualization, speech recognition, event detection, and analysis can operate simultaneously without requiring the user to constantly switch modes.

The platform is intended for:

- Real-time acoustic and environmental monitoring
- Audio engineering
- Field recording
- Speech enhancement
- Audio restoration
- Forensic audio review
- Acoustic research
- Environmental sound analysis
- Audio experimentation
- Portable/mobile monitoring
- Professional and educational audio workflows

The project is designed to evolve into a scalable professional acoustic intelligence workstation while preserving the stable core audio engine.

---

# Core Capabilities

The following list describes the hosted SYNSOUND web/PWA application's feature scope and intended platform capabilities. It is **not** a claim that every item is implemented natively in Android or independently validated in the Android wrapper. Native Android release behavior is documented separately below.

Hosted web/PWA capabilities include or are designed to support:

- Persistent microphone monitoring
- Real-time recording
- Raw and processed recording paths
- Live headphone monitoring
- Gain control
- Noise reduction
- Speech isolation
- Speech enhancement
- Dynamic range processing
- Graphic EQ
- Parametric EQ
- Dynamic EQ
- Frequency targeting
- Mastering
- Multiband processing
- Limiting
- True-peak limiting where supported
- Maximization
- Transient shaping
- De-essing
- Harmonic enhancement
- Spectral shaping
- Stereo imaging
- Mid/Side processing where appropriate
- FFT spectrum analysis
- Spectrograms
- Waveform visualization
- Oscilloscope visualization
- Frequency tracking
- Frequency activity monitoring
- Signal-quality monitoring
- Infrasonic analysis
- Ultrasonic analysis
- Acoustic event detection
- Environmental analysis
- Speech-to-text
- Live transcription
- Offline-capable speech processing
- SYN-ENGINE
- AI-assisted enhancement
- AI-assisted analysis
- Forensic audio workflows
- Presets
- Projects
- Automation
- Diagnostics
- Performance monitoring
- Modular plugin-ready architecture

---

# Architecture

SYNSOUND follows a modular architecture based on separation of concerns, real-time performance, non-destructive processing, predictable state management, extensibility, and platform independence where practical.

High-level architecture:

```text
                         USER INTERFACE
                               │
                               ▼
                    ┌─────────────────────┐
                    │ Application         │
                    │ Controller          │
                    └──────────┬──────────┘
                               │
             ┌─────────────────┼─────────────────┐
             ▼                 ▼                 ▼
       ┌───────────┐     ┌───────────┐     ┌───────────┐
       │ Audio     │     │ DSP       │     │ AI        │
       │ Engine    │     │ Engine    │     │ Engine    │
       └─────┬─────┘     └─────┬─────┘     └─────┬─────┘
             └─────────────────┼─────────────────┘
                               ▼
                    ┌─────────────────────┐
                    │ Event Bus / Router  │
                    └──────────┬──────────┘
                               │
             ┌─────────────────┼─────────────────┐
             ▼                 ▼                 ▼
       ┌───────────┐     ┌────────────┐    ┌────────────┐
       │ Recording │     │Visualization│    │ Storage    │
       └───────────┘     └────────────┘    └─────┬──────┘
                                                  ▼
                                          ┌────────────┐
                                          │ Export     │
                                          │ Services   │
                                          └────────────┘
```

The Event Bus/Router minimizes direct dependencies between modules. Individual subsystems should not become responsible for unrelated functionality.

---

# Persistent Audio Architecture

The permanent foundation of SYNSOUND is a centralized audio architecture consisting of:

- Audio Input Manager
- Audio Bus
- Audio Session Manager
- Audio Device Manager
- Audio normalization
- Modular processing graph
- Shared timestamps
- Priority scheduling
- Pipeline isolation

## Audio Input Manager

The Audio Input Manager is the single source of truth for live microphone audio.

The microphone should be opened once during normal operation.

No recorder, analyzer, visualization, speech engine, AI component, DSP module, or plugin should independently access the microphone.

## Audio Bus

The Audio Bus continuously distributes synchronized audio frames to enabled consumers.

Potential consumers include:

- Speech recognition
- SYN-ENGINE
- Recording
- Live monitoring
- DSP
- Parametric EQ
- Dynamic EQ
- Graphic EQ
- Gain
- Dynamics
- Noise reduction
- Speech isolation
- Speech enhancement
- Spectrum analyzer
- Spectrogram
- Oscilloscope
- AI analysis
- Event detection
- Infrasonic analysis
- Ultrasonic analysis
- Future plugins

Every enabled subsystem receives audio from the shared source.

## Synchronized Timestamps

Audio frames should carry synchronized timestamps so that:

- Transcripts
- Recordings
- Waveforms
- Spectrograms
- Spectrum analysis
- AI detections
- Events
- Future editing tools

remain synchronized.

---

# Audio Session & Device Management

## Audio Session Manager

The Audio Session Manager controls the lifecycle of audio processing.

Responsibilities include:

- Initialize audio
- Request microphone permissions
- Manage active sessions
- Detect microphone changes
- Handle device switching
- Recover from interruptions
- Safely shut down audio processes
- Handle sleep/wake transitions

It should gracefully handle:

- Built-in microphones
- Bluetooth microphones
- Wired headsets
- USB microphones
- Permission changes
- Device interruptions

## Audio Device Manager

The Audio Device Manager should expose:

- Device name
- Input source
- Sample rate
- Channel count
- Availability
- Active device

Input devices should be switchable without unnecessarily restarting SYNSOUND.

The architecture is prepared for future:

- Multiple microphones
- Stereo inputs
- External sensors
- Audio interfaces

---

# Audio Format Normalization

Incoming audio passes through a common normalization layer before downstream processing.

The normalization layer handles:

- Sample-rate conversion
- Channel conversion
- Bit-depth conversion
- Buffer normalization
- Audio-frame timing

This gives downstream DSP and speech systems a consistent internal representation.

---

# Buffer Management

SYNSOUND is designed to balance low latency with stable processing.

Dynamic buffer management should help prevent:

- Audio crackling
- Dropouts
- Buffer underruns
- Delayed transcription
- Desynchronization

Buffer behavior may adapt to device performance while protecting continuous monitoring and recording.

---

# Priority Processing

Latency-sensitive operations receive priority.

Highest-priority operations include:

- Live monitoring
- Speech recognition
- Recording

Less time-sensitive work can execute asynchronously where practical:

- AI analysis
- Advanced feature extraction
- Future machine learning

Heavy processing must not interrupt live monitoring or recording.

---

# Pipeline Isolation

SYNSOUND modules remain independent.

A failure in one subsystem must not unnecessarily disable unrelated systems.

For example:

If speech recognition fails:

- Recording continues.
- DSP continues.
- Visualization continues.
- Audio monitoring continues.
- Another speech engine may be selected.

If AI analysis fails:

- Recording continues.
- DSP continues.
- Speech recognition continues.

The system should degrade gracefully and provide useful diagnostics.

---

# Modular Audio Graph

Processing modules can be dynamically enabled or disabled.

Disabled modules should release unnecessary CPU and memory resources.

New modules should integrate through the Audio Bus and processing graph instead of creating new microphone streams.

This architecture is intended to remain scalable as SYNSOUND grows.

---

# DSP Pipeline

The primary processing concept is:

```text
Input Gain
   ↓
Noise Reduction
   ↓
Speech Isolation
   ↓
Enhancement
   ↓
Dynamics
   ↓
EQ
   ↓
Master
```

DSP modules should remain modular, independently bypassable, and compatible with the centralized audio architecture.

Processing should be non-destructive wherever practical.

---

# Parametric EQ

The **Parametric EQ is a core SYNSOUND feature**.

Each band supports:

- Frequency
- Gain
- Q
- Filter type
- Enable/bypass

Filter types include:

- Bell / Peaking
- Low Shelf
- High Shelf
- High-Pass
- Low-Pass
- Notch
- Band-Pass

The interface supports or is designed for:

- Draggable control points
- Numerical controls
- Frequency labels
- Live FFT overlays
- Live spectrum visualization
- Presets
- Undo
- Redo
- A/B comparison
- Reset
- Copy
- Paste
- Import
- Export
- AI-assisted recommendations

The Parametric EQ is integrated into the dedicated Mastering workspace while retaining its functionality for applicable live and imported-audio workflows.

---

# Dynamic EQ

SYNSOUND includes a professional adaptive Dynamic Equalizer architecture.

Dynamic bands can expose:

- Frequency
- Gain
- Q
- Threshold
- Ratio
- Attack
- Release
- Knee
- Makeup gain
- Amount
- Adaptive detection

Additional architecture includes:

- Intelligent automation
- Sidechain-ready design
- Stereo linking where appropriate
- Real-time gain-reduction meters
- Dynamic frequency visualization
- Live FFT overlays
- Automatic resonance suppression
- Adaptive speech enhancement
- AI-assisted optimization

Dynamic EQ should respond to incoming audio without introducing unstable DSP combinations.

---

# Graphic EQ

The Graphic Equalizer supports:

- 10-band mode
- 15-band mode
- 31-band mode
- Adjustable gain
- Reset
- Copy
- Paste
- Import
- Export
- Preset management
- Intelligent recommendations
- FFT overlays
- Live visualization
- Smoothing
- Optional high-resolution mode

---

# Frequency Targeting

SYNSOUND includes a dedicated Frequency Targeting concept for focused frequency investigation and processing.

Frequency Targeting works alongside:

- Parametric EQ
- Dynamic EQ
- Graphic EQ
- FFT analysis
- Spectrogram analysis
- Speech enhancement
- Forensic workflows

The goal is to allow users to identify and work on meaningful frequency regions without losing access to the broader live analysis system.

---

# Mastering

SYNSOUND provides a dedicated Mastering workspace with an original professional workflow influenced by modern mastering environments while tailored to acoustic intelligence and speech enhancement.

Modules include:

- Input trim
- Output trim
- Parametric EQ
- Dynamic EQ
- Graphic EQ
- Compressor
- Multiband compressor
- Adaptive compressor
- Expander
- Gate
- Limiter
- True-peak limiter where supported
- Maximizer
- Transient shaping
- De-esser
- Harmonic enhancement
- Harmonic exciter
- Spectral shaping
- Adaptive tonal balancing
- Loudness optimization
- Match-style spectral comparison
- Stereo imaging
- Stereo width
- Mid/Side processing where appropriate
- Dynamic-range optimization
- Clipping prevention
- Crest-factor monitoring
- Output-ceiling management
- Phase analysis
- Stereo-correlation analysis
- LUFS
- RMS
- Peak metering
- Frequency-balance analysis
- Harmonic-balance analysis
- Signal-integrity monitoring
- Noise-floor analysis
- Clipping analysis
- Transient analysis
- Spectrum comparison
- Intelligent mastering recommendations

Processing modules should support, where applicable:

- Enable
- Disable
- Bypass
- Reset
- Presets
- Undo
- Redo
- A/B comparison
- Intelligent suggestions
- Optional automatic optimization
- Seamless integration with the existing DSP chain

---

# Speech Enhancement & Forensic Audio

SYNSOUND has a major focus on recovering difficult-to-hear speech.

The forensic enhancement workflow is intended for difficult recordings such as:

- Distant voices
- Faint speech
- Muffled conversations
- Whispers
- Speech obscured by environmental sound
- Noisy recordings
- Low-SNR recordings
- Outdoor recordings
- Reverberant indoor recordings
- Radio communications
- Body-worn recordings
- Low-quality microphone recordings

The processing chain can combine:

- Noise reduction
- Speech isolation
- Gain optimization
- Dynamic processing
- EQ
- Frequency targeting
- Spectral shaping
- De-essing
- AI-assisted enhancement
- Visualization
- Transcription

Processing should improve intelligibility without falsely presenting reconstructed information as original recorded content.

---

# AI Speech Recovery Engine

The AI Speech Recovery Engine focuses specifically on difficult-to-hear speech.

Its intended applications include:

- Recovering faint speech
- Improving distant speech
- Improving muffled speech
- Reducing environmental masking
- Improving low-SNR recordings
- Improving reverberant speech
- Assisting speech recognition
- Supporting forensic review

AI enhancement should be conservative and gradual. The system should not invent speech or present generated content as authentic source audio.

---

# AI Learning & Adaptation

The AI system is designed to learn characteristics of the recording environment over time.

Potential learned characteristics include:

- Microphone characteristics
- Room acoustics
- Recurring environmental sounds
- Background-noise profiles
- Speech characteristics
- Microphone distance
- Reverberation
- Spectral masking
- Frequency balance
- Clipping tendencies
- Signal-to-noise ratio
- Dynamic range
- Voice presence
- Speech clarity
- Recording quality
- Long-term listening patterns

The system should adapt gradually rather than making abrupt processing changes.

Auto mode may recommend or safely apply enhancements while avoiding unstable DSP combinations.

---

# Real-Time Audio Quality Monitoring

SYNSOUND monitors incoming audio quality for:

- Signal level
- Noise floor
- Clipping
- Distortion
- Signal-to-noise ratio
- Input saturation
- Silence

The application may warn users when input conditions compromise processing or transcription, for example:

- `Input level too low`
- `Background noise affecting transcription`
- `Microphone clipping detected`

---

# Voice Activity Detection

Advanced VAD distinguishes among:

- Speech
- Silence
- Background noise
- Non-speech events

VAD can reduce unnecessary processing while maintaining real-time responsiveness.

---

# Acoustic Analysis

## Spectrum Analyzer

FFT-based analysis provides:

- Frequency
- Amplitude
- Peak hold
- Freeze
- Zoom
- Cursor inspection
- Frequency tracking
- Live frequency activity

## Spectrogram

The spectrogram provides time-frequency visualization for observing changing acoustic content.

## Waveform

Waveform visualization provides time-domain inspection of live and recorded audio.

## Oscilloscope

The oscilloscope provides detailed waveform inspection for periodicity and signal behavior.

---

# Infrasonic & Ultrasonic Analysis

SYNSOUND specifically supports investigation of acoustic content outside conventional audible listening workflows.

Analysis must always respect:

- Microphone bandwidth
- Audio-interface bandwidth
- Device hardware
- Sample rate
- Nyquist limits
- Recording format

The application must never present unsupported frequencies as genuine measurements.

Ultrasonic analysis is emphasized where scientifically and technically appropriate, while infrasonic analysis remains an important SYNSOUND capability.

---

# Acoustic Event Detection

The acoustic intelligence system can detect and classify meaningful audio characteristics and events.

Potential detections include:

- Speech
- Silence
- Transients
- Tones
- Frequency events
- Environmental sounds
- Future configurable acoustic events

Event detection should remain isolated from recording, monitoring, DSP, and visualization so failures do not cascade.

---

# SYN-ENGINE

**SYN-ENGINE** is SYNSOUND's experimental native speech recognition framework.

Its long-term goal is to become the default SYNSOUND speech-recognition and speech-understanding system.

External open-source engines may serve as recognition backends while SYN-ENGINE develops independently.

The architecture is:

```text
Audio Input Manager
        ↓
Audio Bus
        ↓
Noise Reduction
        ↓
Speech Isolation
        ↓
Automatic Gain Optimization
        ↓
Voice Activity Detection
        ↓
Audio Feature Extraction
        ↓
Recognition Core
        ↓
Language Processing
        ↓
Context Correction
        ↓
Punctuation Restoration
        ↓
Capitalization
        ↓
Confidence Analysis
        ↓
Timestamp Generation
        ↓
Live Transcript Output
```

Each stage remains modular and replaceable.

---

# SYN-ENGINE Future Capabilities

The architecture is designed to support:

- Custom acoustic models
- Custom language models
- Adaptive speech learning
- Dynamic vocabulary learning
- Keyword boosting
- Speaker identification
- Speaker separation
- Wake-word detection
- Multiple-language recognition
- Real-time streaming recognition
- Context-aware correction
- Specialized vocabulary packs
- Environmental sound adaptation
- Confidence-based correction
- Automatic error recovery

---

# Speech Engine Manager

SYNSOUND uses a modular Speech Engine Manager.

Engine targets include:

- `AUTO`
- `SYN-ENGINE` experimental
- `Vosk`
- `Coqui STT`
- `sherpa-onnx`
- `PocketSphinx`
- Browser Web Speech API fallback where available

The intended engine pool prioritizes engines that are:

- Completely free
- Usable indefinitely
- Free from subscriptions
- Free from usage quotas
- Compatible with SYNSOUND

Paid APIs, subscription-only services, trials, credit-based services, and services that stop working after usage limits are not part of the intended local speech-engine architecture.

---

# AUTO Speech Engine

AUTO mode selects an appropriate available engine based on:

- Device performance
- CPU
- RAM
- Browser compatibility
- Installed models
- Offline availability
- Language
- Estimated latency

AUTO should dynamically select the best available engine without unnecessary user intervention.

---

# Speech Engine Plugin Interface

Every engine should expose a consistent interface:

```text
Initialize()
LoadModel()
UnloadModel()
Start()
Stop()
Pause()
Resume()
Transcribe()
GetConfidence()
GetStatus()
GetSupportedLanguages()
GetInstalledModels()
```

This allows compatible engines to be swapped without redesigning the rest of SYNSOUND.

---

# Engine Status & Recovery

Speech engines should expose meaningful states such as:

```text
Loading
Initializing
Ready
Listening
Processing
Offline
Model Missing
Downloading
Failed
Recovering
```

If an engine fails, SYNSOUND should attempt an appropriate fallback when another compatible engine is available.

---

# Live Transcription

SYNSOUND is designed for continuous streaming transcription.

The transcript should update progressively while the user is speaking rather than requiring long pauses.

Features include:

- Real-time word updates
- Sentence formation
- Automatic punctuation
- Capitalization
- Confidence indicators
- Timestamp markers
- Error correction
- Search
- Copy
- Export

---

# Timestamp Synchronization

Every transcript segment should contain:

- Start time
- End time
- Duration
- Associated audio position

These timestamps remain synchronized with:

- Recordings
- Waveforms
- Spectrograms
- Spectrum analysis
- Audio events
- Future editing tools

---

# Transcription Context & Vocabulary

## Context Memory

Optional short-term context awareness improves:

- Punctuation
- Sentence formation
- Vocabulary awareness
- Nearby-word relationships
- Transcription correction

This should not require cloud AI.

## Custom Vocabulary

Users can add:

- Names
- Technical terms
- Music terminology
- Scientific terminology
- Project-specific terms
- Custom commands

SYN-ENGINE can prioritize these terms during recognition.

---

# Speech Confidence

Recognized segments should internally calculate confidence.

Confidence information can be displayed where appropriate and used to identify low-confidence transcript sections for review.

---

# Speech Models

Model management supports:

- Installed models
- Available models
- Language
- Version
- Model size
- RAM requirements
- Estimated accuracy
- Status

Where supported, users can:

- Download models
- Remove models
- Update models
- Verify model integrity
- Detect missing models
- Switch models at runtime
- Manage multiple languages

Local speech recognition should operate offline whenever the selected engine supports it.

---

# Recording

Recording controls remain available while live analysis continues.

Recording features include:

- Start
- Stop
- Pause
- Resume
- Recording timer
- Raw recording
- Processed recording
- Waveform
- Peak/RMS meters
- Clipping detection
- Markers
- Notes
- Rolling buffer
- Pre-record buffer
- Recording metadata
- Timestamp synchronization
- Export
- Recording management

Recording must not disable live DSP, visualization, monitoring, or analysis.

---

# Import & Playback

Supported formats may include:

- WAV
- MP3
- FLAC
- M4A
- AAC
- Other browser/device-supported formats

Playback supports:

- Play
- Pause
- Stop
- Seek
- Speed control
- Loop
- A/B playback

Imported tracks can be analyzed, processed, mastered, and transcribed where supported.

---

# Monitoring Dashboard

The primary workspace is a dedicated real-time monitoring dashboard centered around live analysis rather than settings.

It can display:

- Spectrogram
- Spectrum analyzer
- Waveform
- Frequency activity
- Recording status
- Monitoring status
- AI processing status
- Speech detection status
- Event timeline
- Live transcript
- Signal quality
- Microphone status
- Processing latency
- Sample rate
- Active preset
- Active workspace
- CPU usage
- Memory usage
- Other live diagnostics

Users can customize visible widgets, resize panels, rearrange monitoring components, and save workspace layouts.

The design principle is:

> Everything important should remain visible while recording.

---

# Workspaces

Expandable workspaces include:

- Audio
- Enhancement
- DSP
- Equalizers
- Mastering
- Voice Processing
- Speech Intelligence
- Recording
- Transcription
- Analysis
- Diagnostics
- Presets
- Projects
- Automation
- AI
- Settings

Workspace behavior includes:

- Remember expanded/collapsed state
- Instant searching
- Pin favorites
- Responsive controls
- No interruption to recording
- No interruption to audio processing

Workspace profiles include:

- Monitoring
- Analysis
- Mastering
- Forensics
- Transcription
- Recording
- Minimal
- Custom

---

# Presets

Presets store reusable processing chains and configurations.

Example presets include:

- Podcast
- Interview
- Environmental Monitoring
- Speech Recovery
- Forensic Review
- Music Monitoring

Presets can cover DSP, recording, visualization, AI, theme, and layout configuration where applicable.

---

# Projects

Projects can contain:

- Recordings
- Imported audio
- Processed audio
- Transcripts
- Markers
- Notes
- DSP configurations
- EQ presets
- Sessions
- Analysis information

Original source audio should remain protected whenever practical.

---

# Global Search

Global Search is intended to search:

- Recordings
- Notes
- Markers
- Profiles
- Projects
- Settings
- Future AI events

The goal is to make large SYNSOUND projects easier to navigate without interrupting active audio workflows.

---

# Diagnostics & Developer Tools

Developer Mode provides advanced diagnostics including:

- Performance Monitor
- Buffer Inspector
- Latency Graph
- Logging
- Debug Overlay
- Experimental Features

Audio diagnostics can include:

- Active engine
- Engine version
- Model
- Model version
- Language
- Audio status
- Audio duration
- Sample rate
- Format
- Processing latency
- Confidence
- Failed processing stage
- Error details
- Recovery attempts

Pipeline diagnostics can include:

- Microphone availability
- Input device
- Stream health
- Frame timing
- Buffer status
- Dropped frames
- Processing delay
- CPU usage
- Memory usage
- Module failures

---

# Performance Benchmarking

Speech engines can be benchmarked for:

- Accuracy
- Latency
- Processing speed
- CPU usage
- RAM usage
- Confidence
- Words per second
- Real-time processing factor
- Stability

SYNSOUND's broader performance objectives are:

- Real-time operation
- Low latency
- Efficient memory usage
- Minimal CPU overhead
- Stable long-duration sessions
- Continuous operation

---

# Android Application

The Android application is a lightweight WebView client for the hosted SYNSOUND web service.

The current Android release loads the SYNSOUND web application from:

`https://synsound-beta.base44.app`

The Android layer provides the native application shell, Android microphone permission handling, WebView integration, file selection and downloads, session persistence, navigation, and network/error recovery.

The Android wrapper now includes a native acoustic-event analysis tap integrated with the hosted app's existing Web Audio microphone stream. When microphone monitoring is active, the tap forwards bounded 16 kHz mono PCM frames through an origin-restricted AndroidX WebMessageListener to a Kotlin heuristic event detector and displays a native status indicator. It does not open a second microphone capture, replace the web audio path, or provide definitive forensic identification. Native visualization components and a separate native enhancement chain are not claimed as release features.

**Current Android APK = hosted WebView application plus a validated native acoustic-analysis side path**

**SYNSOUND Web/PWA = hosted application experience; the hosted service remains a network dependency**

---

# Android WebView

The Android WebView is configured for modern web applications with support for:

- JavaScript
- DOM storage
- Local/session storage
- Cookies
- Hardware acceleration
- Web Audio
- Modern web APIs
- Microphone media permissions

Where browser technology cannot reliably provide required low-latency native audio processing, SYNSOUND can use an appropriate native integration, plugin, Web Audio, AudioWorklet, or bridge.

## Native analysis of the existing Web Audio stream

On supported Android System WebView versions, the wrapper registers an origin-restricted WebMessageListener for the exact trusted origin `https://synsound-beta.base44.app`. After the page loads, a small tap attaches to the existing `MediaStreamAudioSourceNode` created by the web app when the user starts microphone monitoring. It forwards bounded, mono PCM16 frames at 16 kHz to the native Kotlin acoustic event detector.

This is a side branch of the web app's already-open microphone stream, not a second microphone capture. The tap's output is muted and does not replace or reroute the web DSP/output path. The native path performs heuristic acoustic event candidate detection only; it does not make definitive forensic identifications or run a second enhancement chain. A small native status chip reports live native analysis and the latest candidate.

- No native `AudioRecord` instance is started by this bridge.
- Raw PCM is processed in memory and is not written to disk by the bridge.
- This bridge does not send PCM to a cloud endpoint.
- Messages are accepted only from the trusted HTTPS origin and main frame, with sample-rate and payload-size checks.
- If WebMessageListener is unavailable, this native tap remains inactive rather than falling back to an unrestricted JavaScript interface.

The tap is installed only after the page has loaded; it becomes active when the web app creates a microphone-backed Web Audio source. The microphone permission remains controlled by the existing Android permission flow.

---

# Android Specifications

| Specification | Value |
|---|---|
| Application Name | `SynSound` |
| Package ID | `com.synsound.app` |
| Target URL | `https://synsound-beta.base44.app` |
| Minimum SDK | `26` / Android 8.0 Oreo |
| Target SDK | `35` / Android 15 |
| Compile SDK | `35` |
| Android Language | Kotlin 2.0 |
| Primary Android Technology | Android WebView |
| Required Permission | `RECORD_AUDIO` |
| Version | `1.0.7` |
| Version Code | `7` |

---

# Android Wrapper Features

The wrapper provides:

- High-performance WebView configuration
- Edge-to-edge layout
- Android window-inset handling
- Gesture/navigation compatibility
- Display-cutout handling
- Web Audio and microphone integration
- Native file uploads
- Native downloads
- Authentication/session persistence
- Connection-error recovery
- Retry functionality
- WebView renderer crash recovery
- Secure WebView configuration
- Android lifecycle integration
- Native Back behavior
- Modern splash-screen support
- Adaptive launcher icons

---

# Security & Privacy

The Android wrapper communicates with the hosted SYNSOUND web service over HTTPS.

Security measures include:

- HTTPS-only primary communication
- Android/WebView certificate validation
- Cleartext traffic disabled
- Runtime microphone permission handling
- No hardcoded credentials or API keys
- WebView debugging disabled in release builds
- Restricted navigation to the SynSound service origin
- No unrestricted JavaScript interfaces; the native audio bridge uses an origin-restricted WebMessageListener

The Android wrapper does not make a claim that microphone audio remains on-device. When microphone access is granted to the hosted web application, audio processing and network handling are controlled by that remote application and its service infrastructure.

# Microphone Privacy

Microphone access is controlled through the standard Android permission system.

The Android wrapper requests microphone access only when the hosted SynSound web application requests audio capture from the trusted SynSound service origin. The wrapper does not claim that microphone audio remains on-device.

Users can manage microphone access through Android system settings.

---

# Accessibility

SYNSOUND is designed to support:

- Large text
- High contrast
- Reduced animations
- Touch optimization
- Keyboard navigation on desktop

Accessibility should remain compatible with live monitoring and processing.

---

# Technology Stack

SYNSOUND is a hybrid platform rather than a single-language application.

| Layer | Technology |
|---|---|
| Web Application | Progressive Web App |
| Web Platform | Base44 |
| Browser Audio | Web Audio API |
| Real-Time Web Processing | AudioWorklet where supported |
| Android Application | Native Android |
| Android Language | Kotlin 2.0 |
| Android UI Environment | Android WebView |
| Speech Architecture | Modular Speech Engine Manager |
| Speech Framework | SYN-ENGINE |
| Audio Architecture | Persistent Audio Input Manager + Audio Bus |
| DSP Architecture | Modular Processing Pipeline |
| Application Coordination | Application Controller + Event Bus / Router |

The exact implementation language of individual Base44-generated web components may evolve. Kotlin 2.0 specifically identifies the Android layer.

---

# Project Specifications

| Specification | Value |
|---|---|
| Application | `SynSound` |
| Package ID | `com.synsound.app` |
| Web Application | `https://synsound-beta.base44.app` |
| Platform | Android + modern web browsers |
| Web Architecture | PWA |
| Android Architecture | Native Android wrapper |
| Android Language | Kotlin 2.0 |
| Minimum SDK | 26 |
| Target SDK | 35 |
| Compile SDK | 35 |
| Version | `1.0.7` |
| Version Code | `7` |
| Primary Permission | `RECORD_AUDIO` |
| Android Technology | WebView + native integration |

---

# Project Structure

```text
SYNSOUND/
├── app/
│   ├── build.gradle.kts
│   ├── proguard-rules.pro
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/synsound/app/
│       │   └── MainActivity.kt
│       └── res/
│           ├── drawable/
│           ├── layout/
│           ├── mipmap-*/
│           ├── values/
│           └── xml/
├── gradle/
│   └── wrapper/
├── build.gradle.kts
├── settings.gradle.kts
└── gradle.properties
```

The web/PWA portion is maintained through the SYNSOUND/Base44 development environment.

---

# Getting Started

## Requirements

Android development requires:

- Android Studio
- Android SDK 35
- Compatible JDK
- Android SDK Build Tools
- Appropriate Gradle tooling
- Android device or emulator

## Debug Build

```bash
./gradlew assembleDebug
```

Windows:

```powershell
.\gradlew.bat assembleDebug
```

APK output:

```text
app/build/outputs/apk/
```

## Release Build

```bash
./gradlew assembleRelease
```

Windows:

```powershell
.\gradlew.bat assembleRelease
```

Release signing credentials must be securely managed and must never be committed to the repository.

### GitHub release signing setup

GitHub Release APKs are signed with a persistent release keystore. CI deliberately does not create a temporary debug key or publish an unsigned APK as a release asset. Before creating a version tag, configure these repository Actions secrets under **Settings → Secrets and variables → Actions**:

- `RELEASE_KEYSTORE_BASE64`: the base64-encoded contents of the release keystore file.
- `RELEASE_STORE_PASSWORD`: the keystore password.
- `RELEASE_KEY_ALIAS`: the signing key alias.
- `RELEASE_KEY_PASSWORD`: the signing key password.

Create the release keystore locally and store a secure backup outside the repository. For example:

```bash
keytool -genkeypair -v -keystore synsound-release.jks -alias synsound-release -keyalg RSA -keysize 2048 -validity 10000
base64 -w 0 synsound-release.jks
```

Copy the base64 output into the `RELEASE_KEYSTORE_BASE64` secret and enter the same alias and passwords in their respective secrets. **Never commit the keystore or paste its contents into issues, pull requests, or chat.** Keep the same keystore for every GitHub APK release so future releases can update installations signed with it. The release workflow verifies that the APK signature is valid and that the Git tag matches the app's `versionName`; it stops instead of publishing if signing is not configured. F-Droid builds are a separate distribution channel and may use F-Droid's own signing key.

---

# Development Philosophy

SYNSOUND follows these principles:

### Real Audio First

All audio measurements, processing, transcription, visualization, and detection must operate on actual audio data.

### No Fake Functionality

The application must never present fake meters, waveforms, transcription, spectral measurements, events, or analysis as real results.

### One Persistent Audio Source

The microphone is owned by the centralized Audio Input Manager and distributed through the Audio Bus.

### Hardware-Aware Analysis

Frequency analysis must respect actual device and sample-rate limitations.

### Non-Destructive Processing

Original recordings should remain protected whenever practical.

### Modular DSP

Processors remain independently controllable and replaceable.

### Offline-First Where Practical

Free and local processing should be preferred when technically feasible.

### Graceful Failure

Individual subsystem failures must not unnecessarily crash unrelated systems.

### Extensibility

Future modules should integrate through existing architecture rather than creating competing pipelines.

### Stability Before Refactoring

The proven persistent microphone, shared audio pipeline, monitoring architecture, recording engine, DSP framework, and processing chain should not be unnecessarily redesigned or replaced.

---

# Reliability & Regression Requirements

SYNSOUND development is cumulative.

Existing functionality should not be removed, simplified, or regressed unless explicitly superseded.

Before significant changes, the project should audit:

- Original specification
- Previous patches
- Feature requests
- Bug fixes
- Existing implementations
- Hidden/disabled functionality
- Placeholder systems
- Inconsistent functionality

The goal is to complete the platform rather than repeatedly rebuild it.

## Regression Validation

Validate:

- Monitoring
- Recording
- Importing
- Exporting
- Transcription
- Parametric EQ
- Dynamic EQ
- Graphic EQ
- DSP modules
- AI enhancement
- Presets
- Diagnostics
- Visualization
- Automation
- Projects
- Workspaces
- UI controls

Every visible:

- Button
- Switch
- Slider
- Dropdown
- Graph
- Analyzer
- Menu
- Preset
- Workspace

should perform its intended function.

## DSP Combination Testing

Every DSP module should be tested:

- Individually
- In combinations
- With every applicable preset
- With `ARM ALL`

Testing should verify:

- Stable routing
- Predictable gain staging
- Acceptable latency
- Correct processing order
- No feedback
- No oscillation
- No clipping
- No dropouts
- No unexpected silence
- No distortion
- No crashes
- No unstable interactions

---

# Performance

SYNSOUND is designed for:

- Real-time operation
- Low latency
- Efficient memory usage
- Minimal CPU overhead
- Stable long-duration sessions
- Continuous operation

Mobile optimization should consider:

- Battery usage
- RAM
- CPU
- Thermal behavior
- Audio stability
- Visualization performance
- Processing latency

Disabled processing modules should release unnecessary resources.

Heavy asynchronous work must not interrupt recording or monitoring.

---

# Current Development Status

**Current Android wrapper source:** 1.0.7  
**Version code:** 7  
**Stage:** Active beta development

Version 1.0.7 adds native handling for Blob-based downloads created by the hosted web application. The trusted-origin WebView bridge transfers Blob data in bounded chunks and saves it through Android's download storage APIs. The existing HTTPS download path remains supported. This is a wrapper-level compatibility change; it does not modify or replace the hosted Base44 DSP engine.

**GitHub verification:** The workflow for upstream commit `33cccf19b8f49d942853e5b9a2caac5ee4f7eb18` passed unit tests, the native-audio test APK build, and the unsigned release APK build. The signing/publish job was skipped because this commit was not a tagged release. A signed GitHub Release has not been published from this commit. Real-device recording save/playback verification remains outstanding.

**F-Droid status:** [fdroiddata MR !63655](https://gitlab.com/fdroid/fdroiddata/-/merge_requests/63655) was merged into the official repository on December 22, 2026. The corrected metadata-ordering pipeline and the official merge-request pipeline both passed. The official metadata now lists category `Multimedia`, website `https://synovamedia.com`, retains the `NonFreeNet` and `TetheredNet` disclosures, and includes builds 1.0.6 and 1.0.7, with 1.0.7 as the current metadata version. The approved short and full descriptions are maintained in this repository's Fastlane metadata. The F-Droid index/public listing refresh has not yet been independently verified.

**Screenshots:** The current F-Droid screenshot set has not been replaced. New screenshots are still pending capture and addition under `fastlane/metadata/android/en-US/images/phoneScreenshots/`. Once those assets are committed, the F-Droid listing can ingest them from the upstream source repository; the merged metadata MR already records the screenshot follow-up.

**Native offline WAV analysis:** [PR #11](https://github.com/Neurosyn-Dev/SYNSOUND/pull/11) remains a separate draft and is not included in the current 1.0.7 F-Droid build. Its release target must be reconciled with the already-assigned 1.0.7 version before it is considered for a future release. [PR #8](https://github.com/Neurosyn-Dev/SYNSOUND/pull/8) is closed as superseded by PR #11.

Current priorities include:

- Physical-device verification of recording and other Blob-based downloads
- Capture and commit the new F-Droid screenshots
- Verify the F-Droid public index/listing refresh
- Reconcile the separate native offline WAV analysis draft with a future version
- Continue WebView, microphone-permission, and hosted-service regression checks

Beta builds may contain incomplete or experimental functionality, changing layouts, rendering issues, and ongoing performance tuning.

---

# Bug Reporting

When reporting a SYNSOUND issue, provide:

- Device model
- Android version
- Browser version
- Sample rate
- Buffer size
- Feature being used
- Reproduction steps
- Expected behavior
- Actual behavior
- Screenshots or recordings where applicable
- Console logs where available

This information improves troubleshooting and future development.

---

# Upgrading Between Beta Releases

Before upgrading:

1. Export important recordings.
2. Save custom presets.
3. Read the latest changelog.
4. Restart the application after updating.
5. Review documentation for newly introduced features.

---

# Roadmap

Potential future development includes:

- Expanded native Android audio processing
- Improved background audio behavior
- Additional Bluetooth support
- USB audio improvements
- Native sharing
- Android deep links
- Additional media integrations
- Device-specific optimization
- Advanced AI analysis
- Expanded forensic workflows
- Additional DSP processors
- Improved infrasonic/ultrasonic visualization
- Expanded SYN-ENGINE
- Additional speech models
- Custom acoustic models
- Custom language models
- Adaptive speech learning
- Plugin architecture
- Preset sharing
- Cloud synchronization where appropriate
- GPU-accelerated visualization
- Desktop version
- Broader Android distribution
- Google Play distribution
- Continued F-Droid development

The architecture is intentionally prepared for future expansion without requiring new modules to redesign the core Audio Input Manager, Audio Bus, processing graph, or SYN-ENGINE framework.

---

# Future Architecture

The long-term architecture is intended to support:

- Multiple simultaneous audio processors
- Modular DSP
- Real-time speech recognition
- Offline-first operation
- Expandable AI systems
- Advanced acoustic analysis
- Custom SYN-ENGINE development
- Long-term scalability
- Future plugins
- Future multi-source audio
- External audio interfaces
- Advanced hardware integrations

All future features should build upon the centralized audio architecture.

---

# Links

**SYNSOUND Web Application:**  
https://synsound-beta.base44.app/

**Base44:**  
https://base44.com/

**Android Project:**  
This repository

**F-Droid submission:**  
https://gitlab.com/fdroid/fdroiddata/-/merge_requests/63655

---

# License

**MIT License**

This repository is licensed under the MIT License. See [LICENSE](LICENSE) for the complete license text.

---

# About SYNSOUND

**SYNSOUND — INFRASONIC AUDIO INTELLIGENCE SUITE**

SYNSOUND is designed to turn sound into information.

From persistent microphone capture and real-time DSP to Parametric EQ, Dynamic EQ, Graphic EQ, Frequency Targeting, mastering, FFT analysis, spectrograms, transcription, acoustic event detection, forensic speech recovery, AI-assisted enhancement, environmental analysis, and infrasonic/ultrasonic investigation, SYNSOUND brings multiple audio-intelligence workflows into one unified workstation.

**Capture. Analyze. Enhance. Understand.**

**Hear More. See More. Know More.**
