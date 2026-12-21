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

package dev.tehoclient.api.ui;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

import dev.tehoclient.api.Units;
import dev.tehoclient.api.asset.Asset;
import dev.tehoclient.api.protocol.TehoProtocol;
import dev.tehoclient.api.protocol.UiNode;

public final class Node {
	public enum Style {
		DEFAULT, PRIMARY, DANGER, SUBTLE, TITLE, CAPTION
	}

	private final String id;
	private final int kind;
	private String text = "";
	private String value = "";
	private int min;
	private int max;
	private int step;
	private Asset image;
	private String item = "";
	private String player = "";
	private int color;
	private int columns;
	private boolean disabled;
	private String placeholder = "";
	private final List<String> options = new ArrayList<>();
	private long millis;
	private Style style = Style.DEFAULT;
	private int width;
	private int height;
	private String tooltip = "";
	private int hold;
	private String badge = "";
	private String reason = "";
	private boolean copyable;
	private int count;
	private String itemName = "";
	private String lore = "";
	private boolean glint;
	private String key = "";
	private String visibleWhen = "";
	private boolean required;
	private String pattern = "";
	private String error = "";
	private String tags = "";
	private boolean filterable;
	private String header = "";
	private final List<Node> children = new ArrayList<>();

	private Node(String id, int kind) {
		this.id = Units.require(id, "node id");
		this.kind = kind;
	}

	public static Node stack(String id, Node... children) {
		return new Node(id, TehoProtocol.NODE_STACK).add(children);
	}

	public static Node row(String id, Node... children) {
		return new Node(id, TehoProtocol.NODE_ROW).add(children);
	}

	public static Node grid(String id, int columns, Node... children) {
		Node node = new Node(id, TehoProtocol.NODE_GRID).add(children);
		node.columns = Math.max(1, Math.min(12, columns));
		return node;
	}

	/**
	 * A table: a grid with column titles. Add the cells row by row, one node per cell, as many per row as there are titles. The
	 * player can sort by a title (click it again to reverse). Numbers sort as numbers. A client that does not know tables shows the
	 * cells as a plain grid, without the titles.
	 */
	public static Node table(String id, List<String> titles, Node... cells) {
		if (titles == null || titles.isEmpty()) {
			throw new IllegalArgumentException("a table needs at least one column title");
		}
		int columns = Math.min(8, titles.size());
		StringBuilder joined = new StringBuilder();
		for (int i = 0; i < columns; i++) {
			joined.append(i == 0 ? "" : "\n").append(Units.text(titles.get(i), 24).replace("\n", " "));
		}
		Node node = grid(id, columns, cells);
		node.header = joined.toString();
		return node;
	}

	public static Node text(String id, String text) {
		Node node = new Node(id, TehoProtocol.NODE_TEXT);
		node.text = text == null ? "" : text;
		return node;
	}

	public static Node image(String id, Asset image, int width, int height) {
		if (image == null || image.kind() != Asset.Kind.PNG) {
			throw new IllegalArgumentException("images must be PNG assets");
		}
		Node node = new Node(id, TehoProtocol.NODE_IMAGE);
		node.image = image;
		node.width = Math.max(1, Math.min(1024, width));
		node.height = Math.max(1, Math.min(1024, height));
		return node;
	}

	/** A 3D model: an OBJ asset (vertices and faces, up to 30,000 triangles) shown as a slowly turning, flat-shaded picture. */
	public static Node model(String id, Asset obj, int width, int height) {
		if (obj == null || obj.kind() != Asset.Kind.OBJ) {
			throw new IllegalArgumentException("models must be OBJ assets");
		}
		Node node = new Node(id, TehoProtocol.NODE_IMAGE);
		node.image = obj;
		node.width = Math.max(1, Math.min(1024, width));
		node.height = Math.max(1, Math.min(1024, height));
		return node;
	}

	public static Node item(String id, String item) {
		Node node = new Node(id, TehoProtocol.NODE_ITEM);
		node.item = Units.item(item);
		return node;
	}

	public static Node button(String id, String label) {
		Node node = new Node(id, TehoProtocol.NODE_BUTTON);
		node.text = label == null ? "" : label;
		return node;
	}

	public static Node toggle(String id, String label, boolean on) {
		Node node = new Node(id, TehoProtocol.NODE_TOGGLE);
		node.text = label == null ? "" : label;
		node.value = on ? "true" : "false";
		return node;
	}

	public static Node slider(String id, String label, int min, int max, int step, int value) {
		Node node = new Node(id, TehoProtocol.NODE_SLIDER);
		node.text = label == null ? "" : label;
		node.min = Math.min(min, max);
		node.max = Math.max(min, max);
		node.step = Math.max(1, step);
		node.value = String.valueOf(Math.max(node.min, Math.min(node.max, value)));
		return node;
	}

	public static Node input(String id, String label, String placeholder, int maxLength) {
		Node node = new Node(id, TehoProtocol.NODE_INPUT);
		node.text = label == null ? "" : label;
		node.placeholder = placeholder == null ? "" : placeholder;
		node.max = Math.max(1, Math.min(256, maxLength));
		return node;
	}

	public static Node select(String id, String label, List<String> options, String selected) {
		Node node = new Node(id, TehoProtocol.NODE_SELECT);
		node.text = label == null ? "" : label;
		node.options.addAll(options);
		node.value = selected == null ? "" : selected;
		return node;
	}

	public static Node list(String id, Node... children) {
		return new Node(id, TehoProtocol.NODE_LIST).add(children);
	}

	public static Node tabs(String id, Node... tabs) {
		for (Node tab : tabs) {
			if (tab.kind != TehoProtocol.NODE_TAB) {
				throw new IllegalArgumentException("tabs only hold Node.tab children");
			}
		}
		return new Node(id, TehoProtocol.NODE_TABS).add(tabs);
	}

	public static Node tab(String id, String label, Node... children) {
		Node node = new Node(id, TehoProtocol.NODE_TAB).add(children);
		node.text = label == null ? "" : label;
		return node;
	}

	public static Node progress(String id, String label, double fraction) {
		Node node = new Node(id, TehoProtocol.NODE_PROGRESS);
		node.text = label == null ? "" : label;
		node.value = String.valueOf(Math.max(0, Math.min(10000, Math.round(fraction * 10000))));
		return node;
	}

	public static Node head(String id, UUID player, int size) {
		Node node = new Node(id, TehoProtocol.NODE_HEAD);
		node.player = Units.id(player);
		node.width = Math.max(8, Math.min(128, size));
		return node;
	}

	public static Node countdown(String id, String label, long endsAtEpochMs) {
		Node node = new Node(id, TehoProtocol.NODE_COUNTDOWN);
		node.text = label == null ? "" : label;
		node.millis = Math.max(0, endsAtEpochMs);
		return node;
	}

	/**
	 * A number the client keeps inside min..max (whole numbers). The client blocks bad values, but always
	 * check the value you receive in CHANGE and SUBMIT.
	 */
	public static Node number(String id, String label, int min, int max, int step, int value) {
		Node node = new Node(id, TehoProtocol.NODE_NUMBER);
		node.text = label == null ? "" : label;
		node.min = Math.min(min, max);
		node.max = Math.max(min, max);
		node.step = Math.max(1, step);
		node.value = String.valueOf(Math.max(node.min, Math.min(node.max, value)));
		return node;
	}

	/**
	 * A button that opens an https link on the player's machine. The client asks the player first and the
	 * server is not involved, so there is no round trip.
	 */
	public static Node link(String id, String label, String url) {
		String clean = url == null ? "" : url.trim();
		if (!clean.toLowerCase(java.util.Locale.ROOT).startsWith("https://") || clean.length() > 256) {
			throw new IllegalArgumentException("link nodes need an https url of at most 256 characters");
		}
		Node node = new Node(id, TehoProtocol.NODE_LINK);
		node.text = label == null ? "" : label;
		node.value = clean;
		return node;
	}

	public static Node divider(String id) {
		return new Node(id, TehoProtocol.NODE_DIVIDER);
	}

	public Node add(Node... nodes) {
		children.addAll(Arrays.asList(nodes));
		return this;
	}

	/** Draws a stack size on an item node (2 to 99; 1 draws none). */
	public Node count(int count) {
		this.count = Math.max(0, Math.min(99, count));
		return this;
	}

	/**
	 * Shows an item with its own name and lore in the hover tooltip. Up to 8 lines of 64 characters; colour
	 * codes are not supported. This is drawn by Teho, in Teho's tooltip, so it cannot pass as a game tooltip.
	 */
	public Node itemInfo(String name, List<String> lines) {
		this.itemName = Units.text(name, 64);
		StringBuilder joined = new StringBuilder();
		if (lines != null) {
			for (int i = 0; i < lines.size() && i < 8; i++) {
				if (i > 0) {
					joined.append('\n');
				}
				joined.append(Units.text(lines.get(i), 64).replace('\n', ' '));
			}
		}
		this.lore = joined.toString();
		return this;
	}

	/** The enchantment shimmer. */
	public Node glint(boolean glint) {
		this.glint = glint;
		return this;
	}

	/**
	 * Presses this node when the player hits a key while the screen is open: one character such as
	 * {@code "r"}, or {@code "Enter"}. Works for buttons without hold-to-confirm. Ignored while a text box has focus.
	 */
	public Node key(String key) {
		this.key = Units.text(key, 8);
		return this;
	}

	/**
	 * Shows this node (and what is inside it) only while another node on the same screen has a value:
	 * {@code visibleWhen("mode", "advanced")}. Checked on the client, so it needs no round trip. Use
	 * {@code "true"} / {@code "false"} for toggles.
	 */
	public Node visibleWhen(String nodeId, String value) {
		this.visibleWhen = Units.text(nodeId, 64) + "=" + Units.text(value, 64);
		return this;
	}

	/** An input must not be empty before it can be submitted. The server still has to check what it receives. */
	public Node required(boolean required) {
		this.required = required;
		return this;
	}

	/** An input's text must match this regular expression to be submitted (up to 120 characters; checked on the client for feedback only). */
	public Node pattern(String regex) {
		this.pattern = Units.text(regex, 120);
		return this;
	}

	/** A short red message under the node, for example "Name already taken". Patch it in and clear it with an empty string. */
	public Node error(String message) {
		this.error = Units.text(message, 96);
		return this;
	}

	/** Extra words that make a row of a filterable list match a search. */
	public Node tags(String tags) {
		this.tags = Units.text(tags, 96);
		return this;
	}

	/** Shows a search box above a list that filters its rows on the client by their text and tags. */
	public Node filterable(boolean filterable) {
		this.filterable = filterable;
		return this;
	}

	public Node style(Style style) {
		this.style = style == null ? Style.DEFAULT : style;
		return this;
	}

	public Node color(int argb) {
		this.color = Units.argb(argb);
		return this;
	}

	public Node disabled(boolean disabled) {
		this.disabled = disabled;
		return this;
	}

	/** Disabled, with a reason the player sees when they click the node (for example "Needs $500"). */
	public Node disabled(boolean disabled, String reason) {
		this.disabled = disabled;
		this.reason = disabled && reason != null ? reason : "";
		return this;
	}

	/** The click is only sent once the player has held the button for this long (100 to 5000 ms). */
	public Node holdToConfirm(int milliseconds) {
		this.hold = milliseconds <= 0 ? 0 : Math.max(100, Math.min(5000, milliseconds));
		return this;
	}

	/** A small marker such as "3" on a button or tab. Empty clears it. Can be patched on its own. */
	public Node badge(String badge) {
		this.badge = badge == null ? "" : badge;
		return this;
	}

	/** Lets the player copy this text (link codes, coordinates, report ids). */
	public Node copyable(boolean copyable) {
		this.copyable = copyable;
		return this;
	}

	/** Text after a number, such as "$". Only used by number nodes. */
	public Node suffix(String suffix) {
		this.placeholder = suffix == null ? "" : suffix;
		return this;
	}

	public Node tooltip(String tooltip) {
		this.tooltip = tooltip == null ? "" : tooltip;
		return this;
	}

	public Node icon(String item) {
		this.item = Units.item(item);
		return this;
	}

	public Node size(int width, int height) {
		this.width = Math.max(0, Math.min(2048, width));
		this.height = Math.max(0, Math.min(2048, height));
		return this;
	}

	public String id() {
		return id;
	}

	public List<Node> children() {
		return Collections.unmodifiableList(children);
	}

	public void flatten(String parent, List<UiNode> out, List<Asset> assets) {
		if (image != null) {
			assets.add(image);
		}
		out.add(new UiNode(id, parent, kind, text, value, min, max, step, image == null ? new byte[0] : image.hash(), item, player, color,
				columns, disabled, placeholder, options, millis, style.ordinal(), width, height, tooltip, hold, badge, reason, copyable, count, itemName, lore, glint, key, visibleWhen, required, pattern, error, tags, filterable, header));
		for (Node child : children) {
			child.flatten(id, out, assets);
		}
	}
}
