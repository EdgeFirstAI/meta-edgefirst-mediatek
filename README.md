# meta-edgefirst-mediatek

EdgeFirst support for MediaTek Genio SoCs, on a BSP built from MediaTek's `meta-mediatek-bsp`, such as Ezurio's EZ BSP. It sits between the generic EdgeFirst software in [meta-edgefirst](https://github.com/EdgeFirstAI/meta-edgefirst) and the vendor repositories, such as `meta-edgefirst-ezurio`.

| Layer | Collection | Depends on | Series |
|-------|------------|------------|--------|
| `mediatek/` | `edgefirst-mediatek` | `edgefirst-foundation`, `mediatek-bsp`, `clang-layer` | scarthgap |

## mediatek/

The appends to `meta-edgefirst`'s capability groups:

| Group | Packages |
|-------|----------|
| `packagegroup-edgefirst-npu` | `mtk-apusys-middleware`, `mtk-apusys-tools`, `neuropilot-bin` (the APU firmware and kernel driver come from the machine configuration) |
| `packagegroup-edgefirst-graphics` | `mali-gpu-driver`, `mali-gpu-udev-rules`, `libmali`, `opencl-icd-loader` |
| `packagegroup-edgefirst-codec` | the `mtk-vcu-driver`, `mtk-vcodec-driver` and `mtk-mdp-driver` packages and `mtk-vpud` |
| `packagegroup-edgefirst-camera` | `mtk-camisp-driver-<soc>`, and with the `nda-mtk` distro feature `mtk-camisp-prebuilts-<soc>` |

### NeuroPilot and TensorFlow Lite

`recipes-nn` holds MediaTek's `neuropilot-bin` and `tensorflowlite-prebuilt` 2.17.0, copied from `meta-nn` tag `rity-scarthgap-v26.0`, so the layer needs no `meta-nn`. The changes from `meta-nn`:

- `neuropilot-bin` requires `meta-mediatek-bsp`'s `mtk-apusys-prebuilt.inc`, so it fetches `mtk-neuropilot-prebuilts` at the same revision as the APU middleware and takes its licence name, `MediaTek-AIoT-SLA-1`, from there. Its package is machine-specific, because the NeuroPilot generation it installs depends on the SoC.
- `tensorflowlite-prebuilt` does not require the `tflite-prebuilt` distro feature, and provides `tensorflow-lite`. The layer sets `PREFERRED_RPROVIDER_tensorflow-lite = "tensorflowlite-prebuilt"`, so nothing EdgeFirst installs pulls `meta-tensorflow`'s `tensorflow-lite`, which installs the same `libtensorflowlite_c.so`. The prebuilt carries the Neuron stable delegate. Its Python runtime (`tflite_runtime`, which brings in Python, NumPy and Pillow) is packaged as `tensorflowlite-prebuilt-python`, and the `label_image` example with its models, about 100 MB, as `tensorflowlite-prebuilt-examples`; neither is installed by default.

The `demo_dla` sample's precompiled `.dla` is not accepted by the NeuroPilot 6 runtime. Compile models on the device with `ncc-tflite --arch=mdla3.0`, as the `benchmark_dla` script does.

## License

This layer is licensed under the [Apache License 2.0](LICENSE). Individual packages have their own licenses — see each recipe's `LICENSE` variable.
