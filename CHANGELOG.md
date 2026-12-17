# Changelog — meta-edgefirst-mediatek

All notable changes to the `meta-edgefirst-mediatek` Yocto layer are documented here.

## Unreleased

### Layer Changes

- The layer carries MediaTek's `neuropilot-bin` and `tensorflowlite-prebuilt` 2.17.0 instead of depending on `meta-nn`; Python and the `label_image` example are optional packages.
- New repository with the `mediatek/` layer for MediaTek Genio on Ezurio EZ BSP (MediaTek 26.0): the capability group appends for NeuroPilot, Mali, the MediaTek video codecs and camera ISP, and `tensorflowlite-prebuilt` as the `tensorflow-lite` provider.
- The `mediatek/` layer depends on version 1 or newer of `meta-edgefirst/foundation`.
