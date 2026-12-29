SUMMARY = "Kaldi speech recognition toolkit (alphacep fork used by Vosk)"
HOMEPAGE = "https://github.com/alphacep/kaldi"
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://COPYING;md5=a10e448a64dbd3723ff3fb2f397fba2e"

# The "vosk" branch is what vosk-api is built against upstream: it uses the
# system OpenFst 1.8 (alphacep/openfst) instead of fetching 1.7.2 at configure.
SRC_URI = " \
    git://github.com/alphacep/kaldi;protocol=https;branch=vosk \
    file://0001-cmake-install-export-to-relative-path.patch \
"
SRCREV = "bc5baf14231660bd50b7d05788865b4ac6c34481"

PV = "5.5+git"

DEPENDS = "openfst openblas"

# cmake/gen_cmake_skeleton.py generates the per-directory CMakeLists.txt
inherit cmake python3native

# Only libraries are needed (for vosk-api): build everything static + PIC so
# that libvosk.so is self-contained and nothing of kaldi lands in the image.
# BLAS/LAPACK: OpenBLAS (with C LAPACK) + Kaldi's bundled CLAPACK headers.
EXTRA_OECMAKE = " \
    -DBUILD_SHARED_LIBS=OFF \
    -DCMAKE_POSITION_INDEPENDENT_CODE=ON \
    -DCMAKE_POLICY_VERSION_MINIMUM=3.5 \
    -DKALDI_VERSION=5.5 \
    -DKALDI_BUILD_EXE=OFF \
    -DKALDI_BUILD_TEST=OFF \
    -DBUILD_TESTING=OFF \
    -DMATHLIB=OpenBLAS \
    -DBLAS_LIBRARIES=openblas \
    -DLAPACK_LIBRARIES= \
    -DCMAKE_DISABLE_FIND_PACKAGE_CUDA=ON \
    -DCMAKE_DISABLE_FIND_PACKAGE_CUDAToolkit=ON \
"

# Only static libraries, headers and CMake config: everything is in -dev and
# -staticdev. Keep an (empty) main package so kaldi-dev stays installable.
ALLOW_EMPTY:${PN} = "1"
