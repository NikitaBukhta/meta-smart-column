SUMMARY = "Smart Column application stack"
inherit packagegroup

RDEPENDS:${PN} = " \
    openssh-sftp-server \
    smart-column-platform \
    pipewire \
    pipewire-tools \
    whisper-model-tiny-q5-1 \
    whisper-model-silero-vad \
    vosk-api \
    vosk-model-small-ru-0.22 \
"
