# Mali: the kernel driver, its udev rules, the userspace and the OpenCL ICD loader.
RDEPENDS:${PN} += " \
    mali-gpu-driver \
    mali-gpu-udev-rules \
    libmali0 \
    opencl-icd-loader \
"
