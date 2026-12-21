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

public final class Notify implements Message {
	public final String id;
	public final String title;
	public final String body;
	public final int accent;
	public final int durationMs;
	public final boolean sound;
	public final java.util.List<NotifyAction> actions;
	/** An item id for the icon, or empty. */
	public final String iconItem;
	/** A player uuid whose head is the icon, or empty. */
	public final String iconHead;
	/** Tell the server if nothing was chosen before the card went away. */
	public final boolean report;

	public Notify(String id, String title, String body, int accent, int durationMs, boolean sound) {
		this(id, title, body, accent, durationMs, sound, null, "", "", false);
	}

	public Notify(String id, String title, String body, int accent, int durationMs, boolean sound,
			java.util.List<NotifyAction> actions, String iconItem, String iconHead, boolean report) {
		this.actions = actions == null ? java.util.Collections.<NotifyAction>emptyList()
				: java.util.Collections.unmodifiableList(new java.util.ArrayList<>(actions));
		this.iconItem = iconItem == null ? "" : iconItem;
		this.iconHead = iconHead == null ? "" : iconHead;
		this.report = report;
		this.id = id == null ? "" : id;
		this.title = title == null ? "" : title;
		this.body = body == null ? "" : body;
		this.accent = accent;
		this.durationMs = durationMs;
		this.sound = sound;
	}

	@Override
	public int type() {
		return TehoProtocol.NOTIFY_SHOW;
	}

	@Override
	public void write(WireWriter out) {
		out.string(1, id);
		out.string(2, title);
		out.string(3, body);
		out.fixed32(4, accent);
		out.uint(5, Math.max(0, durationMs));
		out.bool(6, sound);
		// Newer fields are only written when set, so older frames stay byte-identical.
		for (NotifyAction action : actions) {
			WireWriter nested = new WireWriter();
			action.write(nested);
			out.bytes(7, nested.toByteArray());
		}
		if (!iconItem.isEmpty()) {
			out.string(8, iconItem);
		}
		if (!iconHead.isEmpty()) {
			out.string(9, iconHead);
		}
		if (report) {
			out.bool(10, true);
		}
	}

	static Notify read(WireReader in) {
		String id = "";
		String title = "";
		String body = "";
		int accent = 0;
		int durationMs = 0;
		boolean sound = false;
		java.util.List<NotifyAction> actions = new java.util.ArrayList<>();
		String iconItem = "";
		String iconHead = "";
		boolean report = false;
		while (in.hasNext()) {
			switch (in.nextField()) {
				case 1:
					id = in.readString(TehoProtocol.MAX_STRING);
					break;
				case 2:
					title = in.readString(TehoProtocol.MAX_STRING);
					break;
				case 3:
					body = in.readString(TehoProtocol.MAX_STRING);
					break;
				case 4:
					accent = in.readFixed32();
					break;
				case 5:
					durationMs = in.readUint();
					break;
				case 6:
					sound = in.readBool();
					break;
				case 7:
					byte[] actionItem = in.readBytes(Chunking.MAX_STREAM);
					if (actions.size() < 4) {
						actions.add(NotifyAction.read(new WireReader(actionItem)));
					}
					break;
				case 8:
					iconItem = in.readString(TehoProtocol.MAX_STRING);
					break;
				case 9:
					iconHead = in.readString(TehoProtocol.MAX_STRING);
					break;
				case 10:
					report = in.readBool();
					break;
				default:
					in.skip();
			}
		}
		return new Notify(id, title, body, accent, durationMs, sound, actions, iconItem, iconHead, report);
	}

	@Override
	public String toString() {
		return "Notify{id=" + id + ", title=" + title + ", body=" + body + ", accent=" + Integer.toHexString(accent)
				+ ", durationMs=" + durationMs + ", sound=" + sound + "}";
	}
}
