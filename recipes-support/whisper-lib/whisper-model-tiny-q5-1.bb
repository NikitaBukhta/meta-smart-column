SUMMARY = "Whisper.cpp multilingual tiny quantized model"
DESCRIPTION = "Pre-quantized 5-bit multilingual tiny model for Whisper.cpp speech-to-text engine"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

WHISPER_MODEL = "ggml-tiny-q5_1.bin"

SRC_URI = "https://huggingface.co/ggerganov/whisper.cpp/resolve/main/${WHISPER_MODEL};name=model;unpack=0"
SRC_URI[model.sha256sum] = "818710568da3ca15689e31a743197b520007872ff9576237bda97bd1b469c3d7"

inherit allarch

S = "${UNPACKDIR}"

do_configure[noexec] = "1"
do_compile[noexec] = "1"

do_install() {
    # /usr/share/whisper/models
    install -d ${D}${datadir}/whisper/models
    install -m 0644 ${UNPACKDIR}/${WHISPER_MODEL} ${D}${datadir}/whisper/models/
}

FILES:${PN} += "${datadir}/whisper/models/${WHISPER_MODEL}"
INHIBIT_PACKAGE_DEBUG_SPLIT = "1"
