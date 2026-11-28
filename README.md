# Minigore 2: Zombies for PS Vita

A Vita port using the same Android engine data bundled in this repository.

## Download and deploy

No source-code setup is required if you only want to install the game:

1. Download this repository as a ZIP.
2. Extract it.
3. Start VitaShell on the PS Vita.
4. Enable FTP: press `SELECT` in VitaShell.
5. Use the displayed Vita IP and port.
6. Open a terminal in the extracted repository folder.
7. Run:

```bash
bash deploy.sh --host 192.168.1.100 --port 1337 --vpk ./build/minigore2.vpk
```

Replace `192.168.1.100` with the IP shown by VitaShell. The FTP port is usually `1337`.

The script uploads:

- `data/` -> `ux0:data/minigore2/`
- the selected VPK -> `ux0:data/` by default

You can upload the VPK to a custom Vita folder by passing `--vpk-folder`:

```bash
bash deploy.sh --host 192.168.1.100 --port 1337 --vpk-folder ux0:your-folder/
```

Replace `ux0:your-folder/` with the Vita folder where you want the VPK uploaded.

Install the uploaded VPK in VitaShell, then launch `MINIGORE2`.

### Environment variables

You can also configure deployment without editing the script:

```bash
export VITA_IP="192.168.1.100"
export VITA_PORT="1337"
export VITA_VPK="./build/minigore2.vpk"
export VITA_VPK_FOLDER="ux0:your-folder/" # Optional; defaults to ux0:data/
bash deploy.sh
```

PowerShell equivalents:

```powershell
$env:VITA_IP="192.168.1.100"
$env:VITA_PORT="1337"
$env:VITA_VPK="C:\path\to\your-minigore2.vpk"
$env:VITA_VPK_FOLDER="ux0:your-folder/" # Optional; defaults to ux0:data/
bash deploy.sh
```

## Use a custom VPK

The deployment script always uses the repository's same `data/` folder. It can upload a local VPK to a custom Vita folder with `--vpk-folder`:

```bash
bash deploy.sh --host 192.168.1.100 --port 1337 --vpk /path/to/custom.vpk --vpk-folder ux0:your-folder/
```

The default VPK folder is `ux0:data/` if `--vpk-folder` is not provided.

## Build from source

Requirements:

- VitaSDK with `VITASDK` set
- CMake
- Make
- Python 3
- Bash

On Linux or a VitaSDK-enabled shell:

```bash
export VITASDK=/usr/local/vitasdk
bash build_all.sh --no-deploy
```

To build and deploy in one command:

```bash
bash build_all.sh --host 192.168.1.100 --port 1337
```

The default built package is `build/minigore2.vpk`.

## Troubleshooting

- `python3 missing`: install Python 3 and make sure `python3` is on `PATH`.
- `bash missing or deploy script not running`: use Git Bash or WSL on Windows.
- FTP connection fails: confirm VitaShell FTP is started, both devices share the same network, and the IP/port are correct.
- Game cannot find assets: keep `data/` at the repository root and upload the complete folder without deleting it.
- Log file: `ux0:data/minigore2/log.txt`

## Download a ready-to-install release

For the easiest installation, open the **Releases** page on GitHub and download:

- `minigore2.vpk` — the Vita installer package
- `minigore2-data.zip` — the game assets and engine data

Do not need Git, GitHub CLI, VitaSDK, or source-code tools unless you want to build the project yourself.

## Create a GitHub release

You can upload a release manually from the GitHub website:

1. Open the repository on GitHub.
2. Select **Releases** on the right side.
3. Select **Create a new release** or **Draft a new release**.
4. Choose a tag such as `v1.0.0`.
5. Enter a title and short description.
6. Drag `build/minigore2.vpk` and `releases/minigore2-data.zip` into the file upload area.
7. Select **Publish release**.

A GitHub Release is separate from the normal source ZIP. It provides direct links for people who do not need the source code.