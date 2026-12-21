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

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class UiNode {
	public final String id;
	public final String parent;
	public final int kind;
	public final String text;
	public final String value;
	public final int min;
	public final int max;
	public final int step;
	public final byte[] asset;
	public final String item;
	public final String player;
	public final int color;
	public final int columns;
	public final boolean disabled;
	public final String placeholder;
	public final List<String> options;
	public final long millis;
	public final int style;
	public final int width;
	public final int height;
	public final String tooltip;
	/** Milliseconds the player must hold a button before the click is sent; 0 for a normal click. */
	public final int hold;
	public final String badge;
	/** Shown when a disabled node is clicked. */
	public final String reason;
	public final boolean copyable;
	/** Stack size drawn on an item (1 to 99); 0 or 1 draws none. */
	public final int count;
	/** Custom name for an item node; empty uses the item's own name. */
	public final String itemName;
	/** Tooltip lines under the name, separated by newlines. */
	public final String lore;
	public final boolean glint;
	/** A key that presses this node while its screen has focus (one character, or a name like Enter). */
	public final String key;
	/** Shown only while another node has a value: {@code "nodeId=value"}. Empty means always shown. */
	public final String visibleWhen;
	public final boolean required;
	/** A regular expression the input's text must match. */
	public final String pattern;
	/** A message shown under the node, for example from a failed check on the server. */
	public final String error;
	/** Words a list row matches when the player types in a filterable list. */
	public final String tags;
	/** A list shows a search box that filters its rows on the client. */
	public final boolean filterable;
	/** On a grid: the column titles, one per line. A grid with a header is a table, and the client lets the player sort it by a title. */
	public final String header;

	private UiNode(UiNode from, String key, String visibleWhen, boolean required, String pattern, String error, String tags, boolean filterable) {
		this(from.id, from.parent, from.kind, from.text, from.value, from.min, from.max, from.step, from.asset, from.item, from.player, from.color,
				from.columns, from.disabled, from.placeholder, from.options, from.millis, from.style, from.width, from.height, from.tooltip, from.hold,
				from.badge, from.reason, from.copyable, from.count, from.itemName, from.lore, from.glint, key, visibleWhen, required, pattern, error,
				tags, filterable, from.header);
	}

	/** This node with the 1.2 fields set. */
	public UiNode withExtras(String key, String visibleWhen, boolean required, String pattern, String error, String tags, boolean filterable) {
		return new UiNode(this, key, visibleWhen, required, pattern, error, tags, filterable);
	}

	/** This node as a table with these column titles, one per line. */
	public UiNode withHeader(String header) {
		return new UiNode(this.id, this.parent, this.kind, this.text, this.value, this.min, this.max, this.step, this.asset, this.item, this.player, this.color, this.columns, this.disabled, this.placeholder, this.options, this.millis, this.style, this.width, this.height, this.tooltip, this.hold, this.badge, this.reason, this.copyable, this.count, this.itemName, this.lore, this.glint, this.key, this.visibleWhen, this.required, this.pattern, this.error, this.tags, this.filterable, header);
	}

	public UiNode(String id, String parent, int kind, String text, String value, int min, int max, int step, byte[] asset, String item, String player, int color, int columns, boolean disabled, String placeholder, List<String> options, long millis, int style, int width, int height, String tooltip) {
		this(id, parent, kind, text, value, min, max, step, asset, item, player, color, columns, disabled, placeholder, options, millis, style, width, height, tooltip, 0, "", "", false);
	}

	public UiNode(String id, String parent, int kind, String text, String value, int min, int max, int step, byte[] asset, String item, String player, int color, int columns, boolean disabled, String placeholder, List<String> options, long millis, int style, int width, int height, String tooltip, int hold, String badge, String reason, boolean copyable) {
		this(id, parent, kind, text, value, min, max, step, asset, item, player, color, columns, disabled, placeholder, options, millis, style, width, height, tooltip, hold, badge, reason, copyable, 0, "", "", false);
	}

	public UiNode(String id, String parent, int kind, String text, String value, int min, int max, int step, byte[] asset, String item, String player, int color, int columns, boolean disabled, String placeholder, List<String> options, long millis, int style, int width, int height, String tooltip, int hold, String badge, String reason, boolean copyable, int count, String itemName, String lore, boolean glint) {
		this(id, parent, kind, text, value, min, max, step, asset, item, player, color, columns, disabled, placeholder, options, millis, style, width, height, tooltip, hold, badge, reason, copyable, count, itemName, lore, glint, "", "", false, "", "", "", false);
	}

	public UiNode(String id, String parent, int kind, String text, String value, int min, int max, int step, byte[] asset, String item, String player, int color, int columns, boolean disabled, String placeholder, List<String> options, long millis, int style, int width, int height, String tooltip, int hold, String badge, String reason, boolean copyable, int count, String itemName, String lore, boolean glint, String key, String visibleWhen, boolean required, String pattern, String error, String tags, boolean filterable) {
		this(id, parent, kind, text, value, min, max, step, asset, item, player, color, columns, disabled, placeholder, options, millis, style, width, height, tooltip, hold, badge, reason, copyable, count, itemName, lore, glint, key, visibleWhen, required, pattern, error, tags, filterable, "");
	}

	public UiNode(String id, String parent, int kind, String text, String value, int min, int max, int step, byte[] asset, String item, String player, int color, int columns, boolean disabled, String placeholder, List<String> options, long millis, int style, int width, int height, String tooltip, int hold, String badge, String reason, boolean copyable, int count, String itemName, String lore, boolean glint, String key, String visibleWhen, boolean required, String pattern, String error, String tags, boolean filterable, String header) {
		this.id = id == null ? "" : id;
		this.parent = parent == null ? "" : parent;
		this.kind = kind;
		this.text = text == null ? "" : text;
		this.value = value == null ? "" : value;
		this.min = min;
		this.max = max;
		this.step = step;
		this.asset = asset == null ? new byte[0] : asset;
		this.item = item == null ? "" : item;
		this.player = player == null ? "" : player;
		this.color = color;
		this.columns = columns;
		this.disabled = disabled;
		this.placeholder = placeholder == null ? "" : placeholder;
		this.options = options == null ? Collections.<String>emptyList() : Collections.unmodifiableList(new ArrayList<>(options));
		this.millis = millis;
		this.style = style;
		this.width = width;
		this.height = height;
		this.tooltip = tooltip == null ? "" : tooltip;
		this.hold = Math.max(0, hold);
		this.badge = badge == null ? "" : badge;
		this.reason = reason == null ? "" : reason;
		this.copyable = copyable;
		this.count = Math.max(0, Math.min(99, count));
		this.itemName = itemName == null ? "" : itemName;
		this.lore = lore == null ? "" : lore;
		this.glint = glint;
		this.key = key == null ? "" : key;
		this.visibleWhen = visibleWhen == null ? "" : visibleWhen;
		this.required = required;
		this.pattern = pattern == null ? "" : pattern;
		this.error = error == null ? "" : error;
		this.tags = tags == null ? "" : tags;
		this.filterable = filterable;
		this.header = header == null ? "" : header;
	}

	public void write(WireWriter out) {
		out.string(1, id);
		out.string(2, parent);
		out.uint(3, kind);
		out.string(4, text);
		out.string(5, value);
		out.sint(6, min);
		out.sint(7, max);
		out.uint(8, step);
		out.bytes(9, asset);
		out.string(10, item);
		out.string(11, player);
		out.fixed32(12, color);
		out.uint(13, columns);
		out.bool(14, disabled);
		out.string(15, placeholder);
		for (String item : options) {
			out.string(16, item);
		}
		out.uint(17, millis);
		out.uint(18, style);
		out.uint(19, width);
		out.uint(20, height);
		out.string(21, tooltip);
		// Newer fields are only written when set, so older frames and clients stay byte-identical.
		if (hold != 0) {
			out.uint(22, hold);
		}
		if (!badge.isEmpty()) {
			out.string(23, badge);
		}
		if (!reason.isEmpty()) {
			out.string(24, reason);
		}
		if (copyable) {
			out.bool(25, true);
		}
		if (count > 1) {
			out.uint(26, count);
		}
		if (!itemName.isEmpty()) {
			out.string(27, itemName);
		}
		if (!lore.isEmpty()) {
			out.string(28, lore);
		}
		if (glint) {
			out.bool(29, true);
		}
		if (!key.isEmpty()) {
			out.string(30, key);
		}
		if (!visibleWhen.isEmpty()) {
			out.string(31, visibleWhen);
		}
		if (required) {
			out.bool(32, true);
		}
		if (!pattern.isEmpty()) {
			out.string(33, pattern);
		}
		if (!error.isEmpty()) {
			out.string(34, error);
		}
		if (!tags.isEmpty()) {
			out.string(35, tags);
		}
		if (filterable) {
			out.bool(36, true);
		}
		if (!header.isEmpty()) {
			out.string(37, header);
		}
	}

	public static UiNode read(WireReader in) {
		String id = "";
		String parent = "";
		int kind = 0;
		String text = "";
		String value = "";
		int min = 0;
		int max = 0;
		int step = 0;
		byte[] asset = new byte[0];
		String item = "";
		String player = "";
		int color = 0;
		int columns = 0;
		boolean disabled = false;
		String placeholder = "";
		List<String> options = new ArrayList<>();
		long millis = 0L;
		int style = 0;
		int width = 0;
		int height = 0;
		String tooltip = "";
		int hold = 0;
		String badge = "";
		String reason = "";
		boolean copyable = false;
		int count = 0;
		String itemName = "";
		String lore = "";
		boolean glint = false;
		String key = "";
		String visibleWhen = "";
		boolean required = false;
		String pattern = "";
		String error = "";
		String tags = "";
		boolean filterable = false;
		String header = "";
		while (in.hasNext()) {
			switch (in.nextField()) {
				case 1:
					id = in.readString(TehoProtocol.MAX_STRING);
					break;
				case 2:
					parent = in.readString(TehoProtocol.MAX_STRING);
					break;
				case 3:
					kind = in.readUint();
					break;
				case 4:
					text = in.readString(TehoProtocol.MAX_STRING);
					break;
				case 5:
					value = in.readString(TehoProtocol.MAX_STRING);
					break;
				case 6:
					min = in.readSint();
					break;
				case 7:
					max = in.readSint();
					break;
				case 8:
					step = in.readUint();
					break;
				case 9:
					asset = in.readBytes(Chunking.MAX_STREAM);
					break;
				case 10:
					item = in.readString(TehoProtocol.MAX_STRING);
					break;
				case 11:
					player = in.readString(TehoProtocol.MAX_STRING);
					break;
				case 12:
					color = in.readFixed32();
					break;
				case 13:
					columns = in.readUint();
					break;
				case 14:
					disabled = in.readBool();
					break;
				case 15:
					placeholder = in.readString(TehoProtocol.MAX_STRING);
					break;
				case 16:
					String optionsItem = in.readString(TehoProtocol.MAX_STRING);
					if (options.size() < TehoProtocol.MAX_LIST) {
						options.add(optionsItem);
					}
					break;
				case 17:
					millis = in.readVarint();
					break;
				case 18:
					style = in.readUint();
					break;
				case 19:
					width = in.readUint();
					break;
				case 20:
					height = in.readUint();
					break;
				case 21:
					tooltip = in.readString(TehoProtocol.MAX_STRING);
					break;
				case 22:
					hold = in.readUint();
					break;
				case 23:
					badge = in.readString(TehoProtocol.MAX_STRING);
					break;
				case 24:
					reason = in.readString(TehoProtocol.MAX_STRING);
					break;
				case 25:
					copyable = in.readBool();
					break;
				case 26:
					count = in.readUint();
					break;
				case 27:
					itemName = in.readString(TehoProtocol.MAX_STRING);
					break;
				case 28:
					lore = in.readString(TehoProtocol.MAX_STRING);
					break;
				case 29:
					glint = in.readBool();
					break;
				case 30:
					key = in.readString(TehoProtocol.MAX_STRING);
					break;
				case 31:
					visibleWhen = in.readString(TehoProtocol.MAX_STRING);
					break;
				case 32:
					required = in.readBool();
					break;
				case 33:
					pattern = in.readString(TehoProtocol.MAX_STRING);
					break;
				case 34:
					error = in.readString(TehoProtocol.MAX_STRING);
					break;
				case 35:
					tags = in.readString(TehoProtocol.MAX_STRING);
					break;
				case 36:
					filterable = in.readBool();
					break;
				case 37:
					header = in.readString(TehoProtocol.MAX_STRING);
					break;
				default:
					in.skip();
			}
		}
		return new UiNode(id, parent, kind, text, value, min, max, step, asset, item, player, color, columns, disabled, placeholder, options, millis, style, width, height, tooltip, hold, badge, reason, copyable, count, itemName, lore, glint, key, visibleWhen, required, pattern, error, tags, filterable, header);
	}

	@Override
	public String toString() {
		return "UiNode{" + "id=" + id + ", " + "parent=" + parent + ", " + "kind=" + kind + ", " + "text=" + text + ", " + "value=" + value + ", " + "min=" + min + ", " + "max=" + max + ", " + "step=" + step + ", " + "asset=" + asset.length + "B" + ", " + "item=" + item + ", " + "player=" + player + ", " + "color=" + Integer.toHexString(color) + ", " + "columns=" + columns + ", " + "disabled=" + disabled + ", " + "placeholder=" + placeholder + ", " + "options=" + options + ", " + "millis=" + millis + ", " + "style=" + style + ", " + "width=" + width + ", " + "height=" + height + ", " + "tooltip=" + tooltip + "}";
	}
}
