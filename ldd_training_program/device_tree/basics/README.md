# Device Tree Basics

## Node

```dts
example {
    compatible = "vendor,example";
    status = "okay";
};
```

## Label

```dts
pinctrl_leds: ledgrp {
    ...
};
```

The label can be referenced elsewhere:

```dts
pinctrl-0 = <&pinctrl_leds>;
```

## Phandle

A phandle is a reference from one Device Tree node to another node.

## Device Tree flow

```text
Hardware
   |
   v
DTS
   |
   v
DTB
   |
   v
Bootloader passes DTB
   |
   v
Linux kernel
```
