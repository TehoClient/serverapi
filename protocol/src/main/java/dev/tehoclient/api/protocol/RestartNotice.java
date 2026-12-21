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

/** The server is about to go down and expects to be back in {@code seconds}. */
public final class RestartNotice implements Message {
	public final int seconds;
	public final String reason;

	public RestartNotice(int seconds, String reason) {
		this.seconds = Math.max(0, seconds);
		this.reason = reason == null ? "" : reason;
	}

	@Override
	public int type() {
		return TehoProtocol.NOTIFY_RESTART;
	}

	@Override
	public void write(WireWriter out) {
		out.uint(1, seconds);
		out.string(2, reason);
	}

	static RestartNotice read(WireReader in) {
		int seconds = 0;
		String reason = "";
		while (in.hasNext()) {
			switch (in.nextField()) {
				case 1:
					seconds = in.readUint();
					break;
				case 2:
					reason = in.readString(TehoProtocol.MAX_STRING);
					break;
				default:
					in.skip();
			}
		}
		return new RestartNotice(seconds, reason);
	}

	@Override
	public String toString() {
		return "RestartNotice{seconds=" + seconds + ", reason=" + reason + "}";
	}
}
