SUMMARY = "OpenFst weighted finite-state transducer library (alphacep fork used by Vosk)"
HOMEPAGE = "https://github.com/alphacep/openfst"
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://COPYING;md5=973381090441f4eb420224655e05e064"

SRC_URI = "git://github.com/alphacep/openfst.git;protocol=https;branch=master"
SRCREV = "18e94e63870ebcf79ebb42b7035cd3cb626ec090"

PV = "1.8.0+git"

inherit autotools

# Same feature set as the upstream Vosk build. Static + PIC only: the archives
# are linked into libvosk.so, nothing of openfst is shipped in the image.
DISABLE_STATIC = ""
EXTRA_OECONF = " \
    --enable-static \
    --disable-shared \
    --with-pic \
    --enable-far \
    --enable-ngram-fsts \
    --enable-lookahead-fsts \
    --disable-bin \
"

do_install:append() {
    # dlopen()able FST extension modules and libtool archives are not used
    rm -rf ${D}${libdir}/fst
    find ${D}${libdir} -name '*.la' -delete
}

# Only static libraries and headers: everything goes to -dev / -staticdev.
ALLOW_EMPTY:${PN} = "1"
