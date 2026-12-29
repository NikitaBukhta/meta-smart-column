SUMMARY = "Vosk offline speech recognition API"
HOMEPAGE = "https://alphacephei.com/vosk/"
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://COPYING;md5=d09bbd7a3746b6052fbd78b26a87396b"

SRC_URI = " \
    git://github.com/alphacep/vosk-api.git;protocol=https;branch=master \
    file://0001-cmake-fix-link-order-for-static-kaldi-openfst.patch \
"

PV = "0.3.75+git"
SRCREV = "62eff59f481bed86f32c16f0b5748902fee6a8f6"

# kaldi + openfst are static (PIC) and get linked into libvosk.so;
# openblas stays a shared runtime dependency (picked up via shlibs).
DEPENDS = "kaldi openfst openblas"

inherit cmake

EXTRA_OECMAKE = "-DBUILD_SHARED_LIBS=ON"
# fail the build instead of shipping a libvosk.so with unresolved symbols
TARGET_LDFLAGS:append = " -Wl,--no-undefined"

FILES_SOLIBSDEV = ""
FILES:${PN} += "${libdir}/libvosk.so"
INSANE_SKIP:${PN} += "dev-so"
