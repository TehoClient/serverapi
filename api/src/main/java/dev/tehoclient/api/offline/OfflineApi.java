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

package dev.tehoclient.api.offline;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * Messages for players who are not on your server right now. They arrive in the player's Teho inbox
 * (launcher and Android app), and only if the player opted into that category for your server.
 * Partnered servers only while the beta runs. Teho limits it to 3 per player per day per server.
 */
public interface OfflineApi {
	/** The categories a player can opt into. */
	enum Category {
		EVENTS, REWARDS, SOCIAL, NEWS, SUMMARY;

		public String wire() {
			return name().toLowerCase(java.util.Locale.ROOT);
		}
	}

	enum Status {
		/** In the player's inbox. */
		DELIVERED,
		/** Not delivered. You are not told why, so you cannot tell who opted out. */
		NOT_DELIVERED,
		/** The player already got today's messages from you. */
		RATE_LIMITED,
		/** No API key, not partnered, or the service could not be reached. */
		REFUSED
	}

	final class Result {
		private final Status status;
		private final String error;

		public Result(Status status, String error) {
			this.status = status;
			this.error = error == null ? "" : error;
		}

		public Status status() {
			return status;
		}

		public String error() {
			return error;
		}

		@Override
		public String toString() {
			return "Offline{" + status + (error.isEmpty() ? "" : ", " + error) + "}";
		}
	}

	boolean enabled();

	/** Title up to 64 characters and body up to 256; longer text is cut. */
	CompletableFuture<Result> send(UUID player, Category category, String title, String body);

	/**
	 * What the player did this session, for their inbox after they leave: for example
	 * {@code summary(uuid, "Today on UnstableMC", List.of("1 h 12 m played", "+$4,300", "2 kills"))}.
	 * The rows are joined into one line of up to 256 characters. It uses the player's opt-in for the
	 * Session summary category and counts toward the same daily limit.
	 */
	default CompletableFuture<Result> summary(UUID player, String title, java.util.List<String> rows) {
		StringBuilder body = new StringBuilder();
		if (rows != null) {
			for (String row : rows) {
				if (row != null && !row.trim().isEmpty()) {
					body.append(body.length() == 0 ? "" : " \u00b7 ").append(row.trim());
				}
			}
		}
		return send(player, Category.SUMMARY, title, body.toString());
	}
}
