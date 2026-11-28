Add-Type -AssemblyName System.Drawing

$root = 'C:\Users\fjisjigi\Downloads\minigore2zombi'
# copy the key art to scratch FIRST (GDI+ locks the source file; we overwrite startup.png later)
$keyArt = Join-Path $root '_gate_logo_src.png'
Copy-Item (Join-Path $root 'sce_sys\livearea\contents\startup.png') $keyArt -Force
$night  = Join-Path $root 'data\assets\Texture2048\BackgroundNightForest.jpg'
$frozen = Join-Path $root 'data\assets\Texture2048\BackgroundFrozenPlains.jpg'

# back up the current livearea
$bak = Join-Path $root '_la_backup2'
New-Item -ItemType Directory -Path $bak -Force | Out-Null
Copy-Item (Join-Path $root 'sce_sys\livearea\contents\bg0.png') $bak -Force
Copy-Item (Join-Path $root 'sce_sys\livearea\contents\startup.png') $bak -Force

function New-Canvas([int]$w, [int]$h) {
    $b = New-Object System.Drawing.Bitmap($w, $h)
    $g = [System.Drawing.Graphics]::FromImage($b)
    $g.InterpolationMode = [System.Drawing.Drawing2D.InterpolationMode]::HighQualityBicubic
    $g.SmoothingMode = [System.Drawing.Drawing2D.SmoothingMode]::HighQuality
    $g.PixelOffsetMode = [System.Drawing.Drawing2D.PixelOffsetMode]::HighQuality
    return $b, $g
}

function Draw-Cover($g, $img, [int]$w, [int]$h) {
    $sar = $img.Width / [double]$img.Height
    $dar = $w / [double]$h
    if ($sar -gt $dar) { $cw = [int]($img.Height * $dar); $ch = $img.Height; $cx = [int](($img.Width - $cw)/2); $cy = 0 }
    else { $cw = $img.Width; $ch = [int]($img.Width / $dar); $cx = 0; $cy = [int](($img.Height - $ch)/2) }
    $g.DrawImage($img, (New-Object System.Drawing.Rectangle 0,0,$w,$h), (New-Object System.Drawing.Rectangle $cx,$cy,$cw,$ch), [System.Drawing.GraphicsUnit]::Pixel)
}

function Draw-Plate($g, [int]$x, [int]$y, [int]$w, [int]$h, [int]$alpha) {
    $path = New-Object System.Drawing.Drawing2D.GraphicsPath
    $r = [int]($h * 0.18)
    $path.AddArc($x, $y, $r*2, $r*2, 180, 90)
    $path.AddArc($x+$w-$r*2, $y, $r*2, $r*2, 270, 90)
    $path.AddArc($x+$w-$r*2, $y+$h-$r*2, $r*2, $r*2, 0, 90)
    $path.AddArc($x, $y+$h-$r*2, $r*2, $r*2, 90, 90)
    $path.CloseFigure()
    $brush = New-Object System.Drawing.SolidBrush ([System.Drawing.Color]::FromArgb($alpha, 8, 10, 8))
    $g.FillPath($brush, $path)
    $pen = New-Object System.Drawing.Pen ([System.Drawing.Color]::FromArgb([int]($alpha*0.9), 120, 140, 60), 2)
    $g.DrawPath($pen, $path)
}

function Get-Logo {
    $img = [System.Drawing.Image]::FromFile($keyArt)
    # logo occupies the upper-left of the key art: crop with margin
    $rect = New-Object System.Drawing.Rectangle 6, 4, 152, 58
    $crop = $img.Clone($rect, $img.PixelFormat)
    return $crop
}

$logo = Get-Logo
Write-Host ("logo crop: " + $logo.Width + "x" + $logo.Height)

# ---------- bg0: Night Forest + logo plaque (840x500) ----------
$nf = [System.Drawing.Image]::FromFile($night)
$b0, $g0 = New-Canvas 840 500
Draw-Cover $g0 $nf 840 500
# darken the whole scene a touch, then a stronger top gradient for the logo
$dim = New-Object System.Drawing.SolidBrush ([System.Drawing.Color]::FromArgb(70, 0, 0, 0))
$g0.FillRectangle($dim, 0, 0, 840, 500)
$grad = New-Object System.Drawing.Drawing2D.LinearGradientBrush((New-Object System.Drawing.Rectangle 0,0,840,330), [System.Drawing.Color]::FromArgb(150,0,0,0), [System.Drawing.Color]::FromArgb(0,0,0,0), [System.Drawing.Drawing2D.LinearGradientMode]::Vertical)
$g0.FillRectangle($grad, 0, 0, 840, 330)
Draw-Plate $g0 120 55 600 230 165
$g0.DrawImage($logo, 155, 78, 530, 190)
$b0.Save((Join-Path $root 'sce_sys\livearea\contents\bg0.png'), [System.Drawing.Imaging.ImageFormat]::Png)
Write-Host 'bg0.png composed (840x500)'
$b0.Dispose(); $g0.Dispose(); $nf.Dispose()

# ---------- bg1: Frozen Plains (840x500), darkened slightly ----------
$fp = [System.Drawing.Image]::FromFile($frozen)
$b1, $g1 = New-Canvas 840 500
Draw-Cover $g1 $fp 840 500
$dim2 = New-Object System.Drawing.SolidBrush ([System.Drawing.Color]::FromArgb(60, 0, 0, 0))
$g1.FillRectangle($dim2, 0, 0, 840, 500)
$grad2 = New-Object System.Drawing.Drawing2D.LinearGradientBrush((New-Object System.Drawing.Rectangle 0,300,840,200), [System.Drawing.Color]::FromArgb(0,0,0,0), [System.Drawing.Color]::FromArgb(170,0,0,0), [System.Drawing.Drawing2D.LinearGradientMode]::Vertical)
$g1.FillRectangle($grad2, 0, 300, 840, 200)
$b1.Save((Join-Path $root 'sce_sys\livearea\contents\bg1.png'), [System.Drawing.Imaging.ImageFormat]::Png)
Write-Host 'bg1.png composed (840x500)'
$b1.Dispose(); $g1.Dispose(); $fp.Dispose()

# ---------- gate startup.png (280x158): dark base + plaque + logo + START ----------
$b2, $g2 = New-Canvas 280 158
$base = [System.Drawing.Image]::FromFile($night)
Draw-Cover $g2 $base 280 158
$dim3 = New-Object System.Drawing.SolidBrush ([System.Drawing.Color]::FromArgb(150, 0, 0, 0))
$g2.FillRectangle($dim3, 0, 0, 280, 158)
Draw-Plate $g2 14 8 252 142 180
$g2.DrawImage($logo, 34, 14, 212, 76)
# START bar
$barRect = New-Object System.Drawing.Rectangle 78, 100, 124, 32
$barPath = New-Object System.Drawing.Drawing2D.GraphicsPath
$barPath.AddArc($barRect.X, $barRect.Y, 26, 26, 180, 90)
$barPath.AddArc($barRect.Right-26, $barRect.Y, 26, 26, 270, 90)
$barPath.AddArc($barRect.Right-26, $barRect.Bottom-26, 26, 26, 0, 90)
$barPath.AddArc($barRect.X, $barRect.Bottom-26, 26, 26, 90, 90)
$barPath.CloseFigure()
$barBrush = New-Object System.Drawing.Drawing2D.LinearGradientBrush($barRect, [System.Drawing.Color]::FromArgb(255, 150, 190, 70), [System.Drawing.Color]::FromArgb(255, 80, 110, 40), [System.Drawing.Drawing2D.LinearGradientMode]::Vertical)
$g2.FillPath($barBrush, $barPath)
$barPen = New-Object System.Drawing.Pen ([System.Drawing.Color]::FromArgb(255, 200, 240, 130), 2)
$g2.DrawPath($barPen, $barPath)
$font = New-Object System.Drawing.Font('Arial', 15, [System.Drawing.FontStyle]::Bold)
$sf = New-Object System.Drawing.StringFormat
$sf.Alignment = [System.Drawing.StringAlignment]::Center
$sf.LineAlignment = [System.Drawing.StringAlignment]::Center
$barRectF = New-Object System.Drawing.RectangleF 78, 100, 124, 32
$g2.DrawString('START', $font, [System.Drawing.Brushes]::White, $barRectF, $sf)
$b2.Save((Join-Path $root 'sce_sys\livearea\contents\startup.png'), [System.Drawing.Imaging.ImageFormat]::Png)
Write-Host 'startup.png composed (280x158)'
$b2.Dispose(); $g2.Dispose(); $base.Dispose()

# ---------- template.xml: page 1 (bg0) + page 2 (bg1) + gate ----------
$tpl = @'
<?xml version="1.0" encoding="utf-8"?>
<livearea style="a1" format-ver="01.00" content-ver="01.00">
  <livearea-background>
    <image>bg0.png</image>
  </livearea-background>
  <gate>
    <startup-image>startup.png</startup-image>
  </gate>
  <livearea-page>
    <livearea-background>
      <image>bg1.png</image>
    </livearea-background>
  </livearea-page>
</livearea>
'@
Set-Content -Path (Join-Path $root 'sce_sys\livearea\contents\template.xml') -Value $tpl -Encoding utf8
Write-Host 'template.xml written (2 pages + gate)'