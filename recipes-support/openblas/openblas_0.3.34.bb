SUMMARY = "OpenBLAS optimized BLAS library with C LAPACK"
DESCRIPTION = "OpenBLAS built without Fortran: LAPACK comes from the bundled \
C translation (C_LAPACK=1), so libgfortran / FORTRAN support is not needed."
HOMEPAGE = "http://www.openmathlib.org/OpenBLAS/"
LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM = "file://LICENSE;md5=5adf4792c949a00013ce25d476a2abc0"

SRC_URI = "git://github.com/OpenMathLib/OpenBLAS.git;protocol=https;nobranch=1;tag=v${PV}"
SRCREV = "e0166008be8e466242aa76b2ff75ce3f0fbf574a"

# Kernel set selected at build time (cross build: no CPU autodetection).
OPENBLAS_TARGET ?= "GENERIC"
OPENBLAS_TARGET:aarch64 ?= "ARMV8"
OPENBLAS_TARGET:x86-64 ?= "CORE2"
# On x86-64 build all kernels and pick the best one at runtime (qemu, real HW).
OPENBLAS_DYNAMIC ?= ""
OPENBLAS_DYNAMIC:x86-64 ?= "DYNAMIC_ARCH=1"

EXTRA_OEMAKE = " \
    CROSS=1 \
    HOSTCC='${BUILD_CC}' \
    CC='${CC}' \
    AR='${AR}' \
    RANLIB='${RANLIB}' \
    TARGET=${OPENBLAS_TARGET} \
    ${OPENBLAS_DYNAMIC} \
    BINARY=64 \
    NOFORTRAN=1 \
    C_LAPACK=1 \
    USE_THREAD=0 \
    USE_LOCKING=1 \
    NO_STATIC=1 \
    NUM_THREADS=64 \
    PREFIX=${prefix} \
    OPENBLAS_INCLUDE_DIR=${includedir} \
    OPENBLAS_LIBRARY_DIR=${libdir} \
    OPENBLAS_BINARY_DIR=${bindir} \
    OPENBLAS_CMAKE_DIR=${libdir}/cmake/openblas \
    OPENBLAS_PKGCONFIG_DIR=${libdir}/pkgconfig \
"

do_compile() {
    # Run the goals one by one: given together to a parallel make, libs and
    # netlib append to the same libopenblas_*.a concurrently and corrupt it
    # ("ar: ... file truncated").
    oe_runmake libs
    oe_runmake netlib
    oe_runmake shared
}

do_install() {
    oe_runmake DESTDIR=${D} install
}

do_install:append() {
    # nothing is installed there (no utilities), drop the empty dir
    rmdir --ignore-fail-on-non-empty ${D}${bindir}
}

# The real library is libopenblas_<core>-r${PV}.so, or libopenblas-r${PV}.so
# with DYNAMIC_ARCH (matches lib*.so); only the plain libopenblas.so link is a
# development file.
FILES_SOLIBSDEV = "${libdir}/libopenblas.so"
FILES:${PN} += "${libdir}/libopenblas*-r${PV}.so"
