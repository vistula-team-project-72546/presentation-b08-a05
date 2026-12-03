# Synthetic narration

The video uses Piper TTS 1.8.0 with the en_US-ljspeech-medium model. It does not imitate either student. The model card identifies the LJ Speech dataset as public domain. Sources: https://huggingface.co/rhasspy/piper-voices/tree/main/en/en_US/ljspeech/medium and https://keithito.com/LJ-Speech-Dataset/.

ONNX Runtime telemetry is disabled before process initialization using ORT_DISABLE_TELEMETRY=1. The local speech model and config are read from disk. No speech-generation network service is used.

Narration text is the complete Notes script in presentation/slides.json and the editable PowerPoint notes; reference citations and rehearsal instructions are separate metadata. The narration is paced slowly for technical English. No silent filler is added to meet the duration requirement. Final measured duration and timing metadata are in doc/VIDEO_VERIFICATION.json after encoding.
