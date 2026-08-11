# Device Tree

Device Tree describes target hardware to Linux.

## Core concepts

```text
DTS
 |
 +-- nodes
 +-- properties
 +-- labels
 +-- phandles
 +-- pinctrl
 +-- GPIO
 |
 v
DTB
 |
 v
Linux kernel
```

## Common properties

```dts
compatible = "...";
status = "okay";
reg = <...>;
interrupts = <...>;
pinctrl-names = "default";
pinctrl-0 = <&pinctrl_example>;
```

## Compile a DTS

A kernel tree normally provides:

```bash
make dtbs
```

Or, when appropriate:

```bash
dtc -I dts -O dtb -o output.dtb input.dts
```

Prefer the kernel's build system for kernel DTS files because includes and
bindings are handled in the BSP/kernel context.
