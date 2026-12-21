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

import java.util.Set;

public interface UiApi {
	boolean open(Screen screen);

	boolean patch(String screenId, Node... nodes);

	boolean remove(String screenId, String... nodeIds);

	boolean retitle(String screenId, String title);

	boolean close(String screenId);

	Set<String> openScreens();

	/**
	 * Asks the player to confirm something, for example before spending money. {@code result} is called
	 * exactly once: {@code true} for the confirm button, {@code false} for cancel, for closing the
	 * screen (Esc), and for the player leaving. Nothing happens unless the player confirms.
	 */
	boolean confirm(String screenId, String title, String message, String confirmLabel, String cancelLabel,
			java.util.function.Consumer<Boolean> result);
}
