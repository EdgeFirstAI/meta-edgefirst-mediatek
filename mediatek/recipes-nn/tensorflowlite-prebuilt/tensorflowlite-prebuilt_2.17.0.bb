DESCRIPTION = "Prebuilt libraries of TensorflowLite"
LICENSE = "BSD-3-Clause & Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=01bb7fe1aa5c0508107d2d7a87af3a9a"

DEPENDS += " libcxx ncurses "
RPROVIDES:${PN} += "tensorflow-lite"

RDEPENDS:${PN} += " \
    libcxx \
    ncurses \
    libstdc++ \
"

SRCREV = "32174a5693fd8b03e2324d9d5f7773ad14b5b81f"
BRANCH = "v2_17_0"
TFLITE_ENABLE_XNNPACK = "0"

SRC_URI += "${AIOT_RITY_URI}/tensorflowlite-prebuilt.git;protocol=https;branch=${BRANCH} \
           "

S = "${WORKDIR}/git"

do_configure[noexec] = "1"
do_buildclean[noexec] = "1"

do_install() {
	oe_runmake install PWD=${S} LIBDIR=${D}${libdir} INCLUDEDIR=${D}${includedir} DATADIR=${D}${datadir} SBINDIR=${D}${sbindir} TFLITE_XNNPACK=${TFLITE_ENABLE_XNNPACK}
	chown -R root:root ${D}${libdir}/
}

PACKAGES =+ "${PN}-python ${PN}-examples"

SUMMARY:${PN}-python = "TensorFlow Lite Python runtime (tflite_runtime)"
FILES:${PN}-python = "${libdir}/python3*/site-packages"
RDEPENDS:${PN}-python = "${PN} python3-core python3-numpy python3-pillow"

SUMMARY:${PN}-examples = "TensorFlow Lite label_image example and its models"
FILES:${PN}-examples = " \
	${sbindir}/label_image \
	${datadir}/label_image/*.pb \
	${datadir}/label_image/*.tflite \
	${datadir}/label_image/*.bmp \
	${datadir}/label_image/*.jpg \
	${datadir}/label_image/*.txt \
	${datadir}/label_image/*.py \
"
RDEPENDS:${PN}-examples = "${PN} ${PN}-python"

FILES:${PN} += " \
	${datadir} \
	${libdir} \
	${libdir}/pkgconfig/*.pc  \
"

FILES_SOLIBSDEV = ""

INHIBIT_SYSROOT_STRIP = "1"
INHIBIT_PACKAGE_DEBUG_SPLIT = "1"
INHIBIT_PACKAGE_STRIP = "1"
INSANE_SKIP:${PN} += "already-stripped dev-so"
