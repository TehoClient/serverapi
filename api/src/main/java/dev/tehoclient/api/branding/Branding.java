/*
 * This file is part of Teho Server API, licensed under the MIT License.
 *
 * Copyright (c) 2026 SGM Studios LTD
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all
 * copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 */

package dev.tehoclient.api.branding;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import dev.tehoclient.api.Units;
import dev.tehoclient.api.asset.Asset;

public final class Branding {
	private final dev.tehoclient.api.protocol.Branding wire;
	private final List<Asset> assets;

	private Branding(dev.tehoclient.api.protocol.Branding wire, List<Asset> assets) {
		this.wire = wire;
		this.assets = Collections.unmodifiableList(assets);
	}

	public static Builder builder(int accentRgb) {
		return new Builder(accentRgb);
	}

	public static Branding reset() {
		return new Branding(new dev.tehoclient.api.protocol.Branding(0, null, null, null, "", true), Collections.<Asset>emptyList());
	}

	public List<Asset> assets() {
		return assets;
	}

	public dev.tehoclient.api.protocol.Branding wire() {
		return wire;
	}

	/** Fonts a theme can ask for. TEHO is the client's own. */
	public enum Font {
		TEHO, SERIF, MONO, ROUNDED
	}

	/** The client's fixed click sounds. NONE, the default, is silence. */
	public enum UiSound {
		NONE, SOFT, WOOD, CHIME, POP, TICK, SWISH
	}

	/** How buttons are shaped when you have not given them art. */
	public enum Shape {
		PILL, BAR, SQUARE
	}

	public static final class Builder {
		private final int accent;
		private Asset logo;
		private Asset banner;
		private Asset background;
		private String tagline = "";
		private final int[] colors = {-1, -1, -1, -1, -1, -1};
		private int radius;
		private final java.util.List<String> tips = new java.util.ArrayList<>();
		private Asset panelFrame;
		private int panelSlice;
		private Asset buttonFrame;
		private Asset buttonHover;
		private int buttonSlice;
		private Shape shape = Shape.PILL;
		private int clickSound;
		private Font font = Font.TEHO;
		private Asset clickAsset;

		private Builder(int accentRgb) {
			this.accent = Units.argb(accentRgb);
		}

		private static Asset png(Asset asset) {
			if (asset != null && asset.kind() != Asset.Kind.PNG) {
				throw new IllegalArgumentException("branding art must be PNG assets");
			}
			return asset;
		}

		public Builder logo(Asset logo) {
			this.logo = png(logo);
			return this;
		}

		public Builder banner(Asset banner) {
			this.banner = png(banner);
			return this;
		}

		public Builder background(Asset background) {
			this.background = png(background);
			return this;
		}

		/** Panel background. The client keeps text readable: a pair under 4.5:1 contrast falls back to Teho's colour. */
		public Builder surface(int rgb) {
			colors[0] = rgb & 0xFFFFFF;
			return this;
		}

		/** Raised parts such as cards and inputs. */
		public Builder surfaceHigh(int rgb) {
			colors[1] = rgb & 0xFFFFFF;
			return this;
		}

		public Builder text(int rgb) {
			colors[2] = rgb & 0xFFFFFF;
			return this;
		}

		public Builder textMuted(int rgb) {
			colors[3] = rgb & 0xFFFFFF;
			return this;
		}

		public Builder positive(int rgb) {
			colors[4] = rgb & 0xFFFFFF;
			return this;
		}

		public Builder danger(int rgb) {
			colors[5] = rgb & 0xFFFFFF;
			return this;
		}

		/**
		 * A nine-slice frame drawn around your screens' content (inside Teho's labelled header, never over it).
		 * {@code slice} is the width in pixels of the border you drew (1 to 32); the middle stretches. Up to 128x128.
		 */
		public Builder panelFrame(Asset frame, int slice) {
			this.panelFrame = png(frame);
			this.panelSlice = Math.max(1, Math.min(32, slice));
			return this;
		}

		/** Art for buttons, nine-slice like {@link #panelFrame}. {@code hover} may be null. Up to 128x64. */
		public Builder buttonFrame(Asset normal, Asset hover, int slice) {
			this.buttonFrame = png(normal);
			this.buttonHover = png(hover);
			this.buttonSlice = Math.max(1, Math.min(32, slice));
			return this;
		}

		public Builder buttonShape(Shape shape) {
			this.shape = shape == null ? Shape.PILL : shape;
			return this;
		}

		/**
		 * Short tips shown at random under the "Joining" card while a player connects to or switches between your
		 * servers (up to 10, 80 characters each). Shown from the next join onward, as the client remembers them.
		 */
		public Builder tips(java.util.List<String> tips) {
			this.tips.clear();
			if (tips != null) {
				this.tips.addAll(tips);
			}
			return this;
		}

		/**
		 * A click sound for buttons on your Teho screens, from the client's fixed set. Played quietly, at most a few times a
		 * second, and players can turn server UI sounds off. Ignored if you also set a custom sound.
		 */
		public Builder clickSound(UiSound sound) {
			this.clickSound = sound == null ? 0 : sound.ordinal();
			return this;
		}

		/**
		 * Your own click sound instead of the fixed set: an OGG asset, at most 32 KB. The client drops anything larger, plays it at a
		 * fixed low volume and never loops it, so it cannot be used as noise. It takes the place of {@link #clickSound(UiSound)}.
		 */
		public Builder clickSound(Asset ogg) {
			if (ogg != null && ogg.kind() != Asset.Kind.OGG) {
				throw new IllegalArgumentException("a click sound must be an OGG asset");
			}
			this.clickAsset = ogg;
			return this;
		}

		/**
		 * The font for your screens' content, from the player's own system fonts: a serif, a monospace or a rounded face. Teho's
		 * header stays Teho's. Custom font files are not supported, and the exact face depends on the player's computer.
		 */
		public Builder font(Font font) {
			this.font = font == null ? Font.TEHO : font;
			return this;
		}

		/** Corner radius in pixels (0 to 16). */
		public Builder radius(int pixels) {
			this.radius = Math.max(0, Math.min(16, pixels));
			return this;
		}

		public Builder tagline(String tagline) {
			this.tagline = tagline == null ? "" : tagline;
			return this;
		}

		public Branding build() {
			List<Asset> assets = new ArrayList<>();
			for (Asset asset : new Asset[] {logo, banner, background, panelFrame, buttonFrame, buttonHover, clickAsset}) {
				if (asset != null) {
					assets.add(asset);
				}
			}
			return new Branding(new dev.tehoclient.api.protocol.Branding(accent, hash(logo), hash(banner), hash(background), tagline, false, colors, radius,
					hash(panelFrame), panelSlice, hash(buttonFrame), hash(buttonHover), buttonSlice, shape.ordinal(), tips,
					clickAsset == null ? clickSound : 0, hash(clickAsset), font.ordinal()),
					assets);
		}

		private static byte[] hash(Asset asset) {
			return asset == null ? new byte[0] : asset.hash();
		}
	}
}
