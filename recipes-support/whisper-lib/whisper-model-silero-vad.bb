SUMMARY = "Silero voice activity detection model for whisper.cpp"
DESCRIPTION = "Silero VAD in ggml format; whisper.cpp uses it to run speech recognition only on the parts of the input that contain speech"
HOMEPAGE = "https://huggingface.co/ggml-org/whisper-vad"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

PV = "6.2.0"

SRC_URI = "https://huggingface.co/ggml-org/whisper-vad/resolve/main/ggml-silero-v${PV}.bin;name=model;unpack=0"
SRC_URI[model.sha256sum] = "2aa269b785eeb53a82983a20501ddf7c1d9c48e33ab63a41391ac6c9f7fb6987"

inherit allarch

S = "${UNPACKDIR}"

do_configure[noexec] = "1"
do_compile[noexec] = "1"

do_install() {
    # /usr/share/whisper/models
    install -Dm 0644 ${UNPACKDIR}/ggml-silero-v${PV}.bin \
        ${D}${datadir}/whisper/models/ggml-silero-v${PV}.bin
}

FILES:${PN} += "${datadir}/whisper/models"
