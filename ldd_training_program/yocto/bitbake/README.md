# BitBake Commands and Variables

## Search/list recipes

```bash
bitbake-layers show-recipes
bitbake-layers show-layers
```

## Environment

```bash
bitbake -e <recipe>
bitbake -e <recipe> | grep '^SRC_URI='
bitbake -e <recipe> | grep '^DEPENDS='
```

## Tasks

```bash
bitbake -c fetch <recipe>
bitbake -c unpack <recipe>
bitbake -c configure <recipe>
bitbake -c compile <recipe>
bitbake -c install <recipe>
bitbake -c package <recipe>
bitbake -c clean <recipe>
```

## Common variables

```text
MACHINE
DISTRO
IMAGE_INSTALL
DEPENDS
RDEPENDS
SRC_URI
S
WORKDIR
D
bindir
libdir
```

## Debugging

```bash
bitbake -e <recipe> > recipe-env.txt
```

Read task logs under the recipe's work directory when a task fails.
