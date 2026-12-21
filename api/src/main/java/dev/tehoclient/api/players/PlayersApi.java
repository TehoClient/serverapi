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

package dev.tehoclient.api.players;

import java.util.UUID;

public interface PlayersApi {
	boolean nametag(Nametag nametag);

	boolean clearNametags(UUID... players);

	boolean tabList(TabList tabList);

	boolean team(Team team);

	boolean removeTeams(String... ids);

	boolean nick(String nick);

	/**
	 * Marks players as speaking, for servers that run a voice mod. Teho shows a small mark after their nametag.
	 * Send the players who are speaking now whenever your voice mod says so; each stays marked for one second
	 * after your last call that names them, so a call every half second keeps the mark steady and stopping
	 * the calls clears it. Small and frequent calls are fine: nothing else about the nametag is resent.
	 */
	boolean speaking(java.util.Collection<UUID> players);
}
