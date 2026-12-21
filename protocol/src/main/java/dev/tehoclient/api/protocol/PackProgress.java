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

/** How far a pack hint's download has got, sent now and then while it runs. Servers on older SDKs ignore it. */
public final class PackProgress implements Message {
	public final String sha1;
	public final long bytes;
	public final long total;

	public PackProgress(String sha1, long bytes, long total) {
		this.sha1 = sha1 == null ? "" : sha1;
		this.bytes = Math.max(0, bytes);
		this.total = Math.max(0, total);
	}

	@Override
	public int type() {
		return TehoProtocol.PACK_PROGRESS;
	}

	@Override
	public void write(WireWriter out) {
		out.string(1, sha1);
		out.uint(2, (int) Math.min(Integer.MAX_VALUE, bytes));
		out.uint(3, (int) Math.min(Integer.MAX_VALUE, total));
	}

	static PackProgress read(WireReader in) {
		String sha1 = "";
		long bytes = 0;
		long total = 0;
		while (in.hasNext()) {
			switch (in.nextField()) {
				case 1:
					sha1 = in.readString(TehoProtocol.MAX_STRING);
					break;
				case 2:
					bytes = in.readUint() & 0xFFFFFFFFL;
					break;
				case 3:
					total = in.readUint() & 0xFFFFFFFFL;
					break;
				default:
					in.skip();
			}
		}
		return new PackProgress(sha1, bytes, total);
	}

	@Override
	public String toString() {
		return "PackProgress{sha1=" + sha1 + ", bytes=" + bytes + ", total=" + total + "}";
	}
}
