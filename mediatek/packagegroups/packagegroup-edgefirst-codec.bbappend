# The video codec, VCU and MDP drivers and the video processing daemon.
RDEPENDS:${PN} += " \
    mtk-vcu-driver-mt8395 \
    mtk-vcu-driver-mt8391 \
    mtk-vcu-driver-mt8365 \
    mtk-vcodec-driver-mt8395 \
    mtk-vcodec-driver-mt8391 \
    mtk-vcodec-driver-mt8365 \
    mtk-mdp-driver-mt8365 \
    mtk-vpud \
"
