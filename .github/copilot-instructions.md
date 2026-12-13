# meta-edgefirst-mediatek

EdgeFirst support for MediaTek Genio SoCs on MediaTek's IoT Yocto (RITY) BSP. Generic EdgeFirst software lives in `meta-edgefirst`; board and vendor content lives in the vendor repositories (such as `meta-edgefirst-ezurio`).

## Rules

- `mediatek/` holds content every Genio build takes: capability group appends and the TensorFlow Lite provider.
- Board, vendor and update content belongs in the vendor repositories.
- Never search `BBLAYERS` for another layer's files.
- Comments say only what the code does. No ticket keys, history or plan vocabulary in anything committed.
- Update `README.md` and `CHANGELOG.md` with every change to the layer's content or interface.
