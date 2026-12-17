require recipes-bsp/mtk-apusys/mtk-apusys-prebuilt.inc

DESCRIPTION = "Prebuilt libraries of Mediatek NeuroPilot"

COMPATIBLE_MACHINE = "mt8395|mt8390|mt8370|mt8391|mt8366"

PACKAGE_ARCH = "${MACHINE_ARCH}"

DEPENDS += " libcxx ncurses "
RDEPENDS:${PN} += " libcxx ncurses libstdc++ zlib "

# OpenCV libraries for mllm_llava, which is installed on NP_VERSION 8.
NP_OPENCV_RDEPS = "libopencv-core libopencv-imgproc libopencv-imgcodecs"
RDEPENDS:${PN} += "${@d.getVar('NP_OPENCV_RDEPS') if d.getVar('NP_VERSION') == '8' else ''}"

PROVIDES = " \
	virtual/libneuron \
"

RPROVIDES:${PN} = " \
	libneuron \
"

NP_VERSION:mt8395 = "6"
NP_VERSION:mt8390 = "6"
NP_VERSION:mt8370 = "6"
NP_VERSION:mt8391 = "8"
NP_VERSION:mt8366 = "8"

do_install() {
	# Header files
	install -d ${D}/${includedir}/neuron/api
	install ${S}/neuron/${NP_VERSION}/usr/include/neuron/api/*.h ${D}/${includedir}/neuron/api

	# Shared libraries
	install -d ${D}/${libdir}
	install -m 0644 ${S}/neuron/${NP_VERSION}/usr/lib64/*.so* ${D}/${libdir}

	# Install llmsdk libraries for NP_VERSION 8
	if [ "${NP_VERSION}" = "8" ] && [ -d "${S}/llmsdk/8/usr/lib64" ]; then
		install -m 0644 ${S}/llmsdk/8/usr/lib64/*.so* ${D}/${libdir}
	fi

	# Tools such as off-line compilers
	install -d ${D}/${sbindir}
	install ${S}/neuron/${NP_VERSION}/usr/sbin/* ${D}/${sbindir}

	# Install llmsdk tools for NP_VERSION 8
	if [ "${NP_VERSION}" = "8" ] && [ -d "${S}/llmsdk/8/usr/sbin" ]; then
		install ${S}/llmsdk/8/usr/sbin/llm_cmdline_tool ${D}/${sbindir}
		install ${S}/llmsdk/8/usr/sbin/mllm_llava ${D}/${sbindir}
	fi

	# Demo application
	install -d ${D}${datadir}/demo_dla
	install ${S}/sample/${NP_VERSION}/usr/share/demo_dla/* ${D}${datadir}/demo_dla
	install -d ${D}${datadir}/benchmark_dla
	install ${S}/sample/${NP_VERSION}/usr/share/benchmark_dla/* ${D}${datadir}/benchmark_dla
}

FILES:${PN} += " \
	${datadir} ${libdir}/*.so \
"
