SUMMARY = "Smart Column application stack"
inherit packagegroup

RDEPENDS:${PN} = " \
    smart-column-platform \
    pipewire \
    pipewire-tools \
    whisper-model-tiny-q5-1 \
    whisper-model-silero-vad \
"
