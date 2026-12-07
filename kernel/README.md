# Kernel source tracking

Keep kernel source checkouts outside this repository until the exact upstream source, license, branch and device match are established. Record findings here.

## Current candidate: SM4450 archive
- Extracted reference path (outside repo): `E:\Virtual-Vivo\Kernel\SM4450`
- Makefile version observed: 6.6.127
- DTS files observed: `sm4450.dtsi`, `sm4450-qrd.dts`
- Board compatible observed: `qcom,sm4450-qrd`, `qcom,sm4450`
- Git metadata: absent in extracted tree
- Match to Y200e: unverified

The reference phone reports kernel 5.10.246. A version mismatch alone does not prove incompatibility, but this candidate must not be selected as the device kernel without source provenance, config, DT, ABI and vendor-module compatibility analysis.
