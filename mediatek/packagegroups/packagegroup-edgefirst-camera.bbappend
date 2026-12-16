# The camera ISP driver for the SoC, and with nda-mtk its prebuilt ISP userspace.
CAMISP_SOC = ""
CAMISP_SOC:mt8370 = "mt8390"
CAMISP_SOC:mt8390 = "mt8390"
CAMISP_SOC:mt8371 = "mt8391"
CAMISP_SOC:mt8391 = "mt8391"
CAMISP_SOC:mt8395 = "mt8395"

RDEPENDS:${PN} += "${@'mtk-camisp-driver-${CAMISP_SOC}' if d.getVar('CAMISP_SOC') else ''}"
RDEPENDS:${PN} += "${@bb.utils.contains('DISTRO_FEATURES', 'nda-mtk', 'mtk-camisp-prebuilts-${CAMISP_SOC}', '', d) if d.getVar('CAMISP_SOC') else ''}"
