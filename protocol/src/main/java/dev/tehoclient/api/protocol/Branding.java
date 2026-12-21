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

package dev.tehoclient.api.protocol;

public final class Branding implements Message {
	public final int accent;
	public final byte[] logo;
	public final byte[] banner;
	public final byte[] background;
	public final String tagline;
	public final boolean reset;
	/** Theme colours as 0xRRGGBB, in the order surface, surfaceHigh, text, textMuted, positive, danger; -1 for unset. */
	public final int[] colors;
	/** Corner radius in pixels, 0 to 16; 0 for the client's own. */
	public final int radius;

	public static final int COLORS = 6;

	/** Nine-slice frame for panels: a 32-byte asset hash (PNG) and the slice width in pixels. */
	public final byte[] panelFrame;
	public final int panelSlice;
	/** Nine-slice frame for buttons, and the same art when hovered. */
	public final byte[] buttonFrame;
	public final byte[] buttonHover;
	public final int buttonSlice;
	/** 0 = Teho's pill, 1 = bar, 2 = square. */
	public final int buttonShape;
	/** Short tips shown at random on the joining card, up to 10 of 80 characters. */
	public final java.util.List<String> tips;
	/** Built-in click sound for your Teho screens: 0 = none, 1 to 6 = the client's fixed set. */
	public final int clickSound;
	/** A custom click sound instead: a 32-byte asset hash (OGG, small and short; the client enforces the limits). */
	public final byte[] clickAsset;

	public static final int SOUNDS = 6;
	/** Font for your screens: 0 = Teho's own, 1 = serif, 2 = monospace, 3 = rounded. System fonts only. */
	public final int font;
	public static final int FONTS = 3;

	public Branding withFont(int font) {
		return new Branding(accent, logo, banner, background, tagline, reset, colors, radius, panelFrame, panelSlice,
				buttonFrame, buttonHover, buttonSlice, buttonShape, tips, clickSound, clickAsset, font);
	}

	public Branding withClick(int clickSound, byte[] clickAsset) {
		return new Branding(accent, logo, banner, background, tagline, reset, colors, radius, panelFrame, panelSlice,
				buttonFrame, buttonHover, buttonSlice, buttonShape, tips, clickSound, clickAsset, font);
	}

	public Branding withTips(java.util.List<String> tips) {
		return new Branding(accent, logo, banner, background, tagline, reset, colors, radius, panelFrame, panelSlice,
				buttonFrame, buttonHover, buttonSlice, buttonShape, tips, clickSound, clickAsset, font);
	}

	public Branding withArt(byte[] panelFrame, int panelSlice, byte[] buttonFrame, byte[] buttonHover, int buttonSlice, int buttonShape) {
		return new Branding(accent, logo, banner, background, tagline, reset, colors, radius, panelFrame, panelSlice,
				buttonFrame, buttonHover, buttonSlice, buttonShape, tips, clickSound, clickAsset, font);
	}

	public Branding(int accent, byte[] logo, byte[] banner, byte[] background, String tagline, boolean reset) {
		this(accent, logo, banner, background, tagline, reset, null, 0);
	}

	public Branding(int accent, byte[] logo, byte[] banner, byte[] background, String tagline, boolean reset,
			int[] colors, int radius) {
		this(accent, logo, banner, background, tagline, reset, colors, radius, null, 0, null, null, 0, 0);
	}

	public Branding(int accent, byte[] logo, byte[] banner, byte[] background, String tagline, boolean reset,
			int[] colors, int radius, byte[] panelFrame, int panelSlice, byte[] buttonFrame, byte[] buttonHover,
			int buttonSlice, int buttonShape) {
		this(accent, logo, banner, background, tagline, reset, colors, radius, panelFrame, panelSlice, buttonFrame, buttonHover,
				buttonSlice, buttonShape, null);
	}

	public Branding(int accent, byte[] logo, byte[] banner, byte[] background, String tagline, boolean reset,
			int[] colors, int radius, byte[] panelFrame, int panelSlice, byte[] buttonFrame, byte[] buttonHover,
			int buttonSlice, int buttonShape, java.util.List<String> tips) {
		this(accent, logo, banner, background, tagline, reset, colors, radius, panelFrame, panelSlice, buttonFrame, buttonHover,
				buttonSlice, buttonShape, tips, 0, null);
	}

	public Branding(int accent, byte[] logo, byte[] banner, byte[] background, String tagline, boolean reset,
			int[] colors, int radius, byte[] panelFrame, int panelSlice, byte[] buttonFrame, byte[] buttonHover,
			int buttonSlice, int buttonShape, java.util.List<String> tips, int clickSound, byte[] clickAsset) {
		this(accent, logo, banner, background, tagline, reset, colors, radius, panelFrame, panelSlice, buttonFrame, buttonHover,
				buttonSlice, buttonShape, tips, clickSound, clickAsset, 0);
	}

	public Branding(int accent, byte[] logo, byte[] banner, byte[] background, String tagline, boolean reset,
			int[] colors, int radius, byte[] panelFrame, int panelSlice, byte[] buttonFrame, byte[] buttonHover,
			int buttonSlice, int buttonShape, java.util.List<String> tips, int clickSound, byte[] clickAsset, int font) {
		this.font = Math.max(0, Math.min(FONTS, font));
		this.clickSound = Math.max(0, Math.min(SOUNDS, clickSound));
		this.clickAsset = clickAsset == null ? new byte[0] : clickAsset;
		java.util.List<String> keptTips = new java.util.ArrayList<>();
		if (tips != null) {
			for (String tip : tips) {
				if (tip != null && !tip.trim().isEmpty() && keptTips.size() < 10) {
					keptTips.add(tip.length() > 80 ? tip.substring(0, 80) : tip);
				}
			}
		}
		this.tips = java.util.Collections.unmodifiableList(keptTips);
		this.panelFrame = panelFrame == null ? new byte[0] : panelFrame;
		this.panelSlice = Math.max(0, Math.min(32, panelSlice));
		this.buttonFrame = buttonFrame == null ? new byte[0] : buttonFrame;
		this.buttonHover = buttonHover == null ? new byte[0] : buttonHover;
		this.buttonSlice = Math.max(0, Math.min(32, buttonSlice));
		this.buttonShape = Math.max(0, Math.min(2, buttonShape));
		int[] kept = new int[COLORS];
		for (int i = 0; i < COLORS; i++) {
			kept[i] = colors != null && i < colors.length && colors[i] >= 0 ? colors[i] & 0xFFFFFF : -1;
		}
		this.colors = kept;
		this.radius = Math.max(0, Math.min(16, radius));
		this.accent = accent;
		this.logo = logo == null ? new byte[0] : logo;
		this.banner = banner == null ? new byte[0] : banner;
		this.background = background == null ? new byte[0] : background;
		this.tagline = tagline == null ? "" : tagline;
		this.reset = reset;
	}

	@Override
	public int type() {
		return TehoProtocol.BRANDING_SET;
	}

	@Override
	public void write(WireWriter out) {
		out.fixed32(1, accent);
		out.bytes(2, logo);
		out.bytes(3, banner);
		out.bytes(4, background);
		out.string(5, tagline);
		out.bool(6, reset);
		// Theme fields are only written when set, so older frames stay byte-identical.
		for (int i = 0; i < COLORS; i++) {
			if (colors[i] >= 0) {
				out.fixed32(7 + i, colors[i]);
			}
		}
		if (radius != 0) {
			out.uint(13, radius);
		}
		if (panelFrame.length > 0) {
			out.bytes(14, panelFrame);
			out.uint(15, panelSlice);
		}
		if (buttonFrame.length > 0) {
			out.bytes(16, buttonFrame);
			out.uint(18, buttonSlice);
		}
		if (buttonHover.length > 0) {
			out.bytes(17, buttonHover);
		}
		if (buttonShape != 0) {
			out.uint(19, buttonShape);
		}
		for (String tip : tips) {
			out.string(20, tip);
		}
		if (clickSound != 0) {
			out.uint(21, clickSound);
		}
		if (clickAsset.length > 0) {
			out.bytes(22, clickAsset);
		}
		if (font != 0) {
			out.uint(23, font);
		}
	}

	static Branding read(WireReader in) {
		int accent = 0;
		byte[] logo = new byte[0];
		byte[] banner = new byte[0];
		byte[] background = new byte[0];
		String tagline = "";
		boolean reset = false;
		int[] colors = {-1, -1, -1, -1, -1, -1};
		int radius = 0;
		byte[] panelFrame = new byte[0];
		int panelSlice = 0;
		byte[] buttonFrame = new byte[0];
		byte[] buttonHover = new byte[0];
		int buttonSlice = 0;
		int buttonShape = 0;
		java.util.List<String> tips = new java.util.ArrayList<>();
		int clickSound = 0;
		byte[] clickAsset = new byte[0];
		int font = 0;
		while (in.hasNext()) {
			int field = in.nextField();
			switch (field) {
				case 1:
					accent = in.readFixed32();
					break;
				case 2:
					logo = in.readBytes(Chunking.MAX_STREAM);
					break;
				case 3:
					banner = in.readBytes(Chunking.MAX_STREAM);
					break;
				case 4:
					background = in.readBytes(Chunking.MAX_STREAM);
					break;
				case 5:
					tagline = in.readString(TehoProtocol.MAX_STRING);
					break;
				case 6:
					reset = in.readBool();
					break;
				case 7:
				case 8:
				case 9:
				case 10:
				case 11:
				case 12:
					colors[field - 7] = in.readFixed32() & 0xFFFFFF;
					break;
				case 13:
					radius = in.readUint();
					break;
				case 14:
					panelFrame = in.readBytes(Chunking.MAX_STREAM);
					break;
				case 15:
					panelSlice = in.readUint();
					break;
				case 16:
					buttonFrame = in.readBytes(Chunking.MAX_STREAM);
					break;
				case 17:
					buttonHover = in.readBytes(Chunking.MAX_STREAM);
					break;
				case 18:
					buttonSlice = in.readUint();
					break;
				case 19:
					buttonShape = in.readUint();
					break;
				case 20:
					String tip = in.readString(TehoProtocol.MAX_STRING);
					if (tips.size() < 10) {
						tips.add(tip);
					}
					break;
				case 21:
					clickSound = in.readUint();
					break;
				case 22:
					clickAsset = in.readBytes(Chunking.MAX_STREAM);
					break;
				case 23:
					font = in.readUint();
					break;
				default:
					in.skip();
			}
		}
		return new Branding(accent, logo, banner, background, tagline, reset, colors, radius, panelFrame, panelSlice,
				buttonFrame, buttonHover, buttonSlice, buttonShape, tips, clickSound, clickAsset, font);
	}

	@Override
	public String toString() {
		return "Branding{" + "accent=" + Integer.toHexString(accent) + ", " + "logo=" + logo.length + "B" + ", " + "banner=" + banner.length + "B" + ", " + "background=" + background.length + "B" + ", " + "tagline=" + tagline + ", " + "reset=" + reset + "}";
	}
}
