# meta-edgefirst-mediatek

EdgeFirst support for MediaTek Genio SoCs, on MediaTek's IoT Yocto (RITY) BSP. It sits between the generic EdgeFirst software in [meta-edgefirst](https://github.com/EdgeFirstAI/meta-edgefirst) and the vendor repositories, such as `meta-edgefirst-ezurio`.

| Layer | Collection | Depends on | Series |
|-------|------------|------------|--------|
| `mediatek/` | `edgefirst-mediatek` | `edgefirst-foundation`, `mediatek-bsp`, `rity`, `nn` | scarthgap |

## mediatek/

The appends to `meta-edgefirst`'s capability groups:

| Group | Packages |
|-------|----------|
| `packagegroup-edgefirst-npu` | `packagegroup-rity-mtk-neuropilot` (APU firmware, driver, middleware, tools, NeuroPilot) |
| `packagegroup-edgefirst-graphics` | `mali-gpu-driver`, `mali-gpu-udev-rules`, `libmali0`, `opencl-icd-loader` |
| `packagegroup-edgefirst-codec` | `packagegroup-rity-mtk-video` |
| `packagegroup-edgefirst-camera` | `packagegroup-rity-mtk-camisp` |

TensorFlow Lite is MediaTek's `tensorflowlite-prebuilt` from `meta-nn`, which carries the Neuron stable delegate. An append makes it provide `tensorflow-lite`, and the layer sets `PREFERRED_RPROVIDER_tensorflow-lite = "tensorflowlite-prebuilt"`, so nothing EdgeFirst installs pulls `meta-tensorflow`'s `tensorflow-lite`, which installs the same `libtensorflowlite_c.so`.

## License

This layer is licensed under the [Apache License 2.0](LICENSE). Individual packages have their own licenses — see each recipe's `LICENSE` variable.
