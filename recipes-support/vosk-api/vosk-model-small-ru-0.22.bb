SUMMARY = "Vosk API model russian small"
DESCRIPTION = "Lightweight wideband model for Android and RPi. WER: 22.71 (audiobooks), 11.79 (golos crowd), 21.34 (golos farfield), 31.97 (youtube)"
HOMEPAGE = "https://alphacephei.com/vosk/models"
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/Apache-2.0;md5=89aea4e17d99a7cacdbeed46a0096b10"

VOSK_MODEL = "vosk-model-small-ru-0.22"

# .zip in SRC_URI pulls unzip-native in automatically and unpacks into ${UNPACKDIR}/${VOSK_MODEL}
SRC_URI = "https://alphacephei.com/vosk/models/${VOSK_MODEL}.zip;name=model"
SRC_URI[model.sha256sum] = "961d5ff98a17f4aa6de69864d0aa71fa5bac682301d2b5d17a3f24c5c99a46d4"

inherit allarch

S = "${UNPACKDIR}/${VOSK_MODEL}"

do_configure[noexec] = "1"
do_compile[noexec] = "1"

do_install() {
    # /usr/share/vosk/models/vosk-model-small-ru-0.22/{am,conf,graph,ivector}
    install -d ${D}${datadir}/vosk/models
    cp -R --no-preserve=ownership ${S} ${D}${datadir}/vosk/models/
    find ${D}${datadir}/vosk/models -type d -exec chmod 0755 {} +
    find ${D}${datadir}/vosk/models -type f -exec chmod 0644 {} +
}

FILES:${PN} += "${datadir}/vosk/models/${VOSK_MODEL}"
INHIBIT_PACKAGE_DEBUG_SPLIT = "1"
INHIBIT_PACKAGE_STRIP = "1"
