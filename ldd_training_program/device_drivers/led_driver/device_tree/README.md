# LED Device Tree

Example pinctrl:

```dts
pinctrl_leds: ledgrp {
    fsl,pins = <
        MX6UL_PAD_SNVS_TAMPER1__GPIO5_IO01 0x1b0b0
        MX6UL_PAD_SNVS_TAMPER2__GPIO5_IO02 0x1b0b0
    >;
};
```

Add the complete LED node and board-specific GPIO definitions here.

After boot, inspect:

```bash
ls /proc/device-tree/
ls /proc/device-tree/<path-to-led-node>/
```
