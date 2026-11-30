/*
 * SPDX-FileCopyrightText: Copyright (c) 2013-2026 Yegor Bugayenko
 * SPDX-License-Identifier: MIT
 */
package com.jcabi.github;

import jakarta.json.JsonValue;
import org.hamcrest.MatcherAssert;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;

/**
 * Repository creation settings tests for {@link Repos.RepoCreate}.
 *
 * @since 0.24
 */
final class RepoCreateTest {

    @Test
    void keepsOriginalSettingsWithoutAddedField() {
        final Repos.RepoCreate initial = new Repos.RepoCreate("sample", false);
        initial.with("has_wiki", JsonValue.TRUE);
        MatcherAssert.assertThat(
            "Adding a field must not change the original settings",
            initial.json().containsKey("has_wiki"),
            Matchers.is(false)
        );
    }

    @Test
    void keepsDerivedSettingsWhenFieldIsReplaced() {
        final Repos.RepoCreate enabled = new Repos.RepoCreate("sample", false)
            .with("has_wiki", JsonValue.TRUE);
        enabled.with("has_wiki", JsonValue.FALSE);
        MatcherAssert.assertThat(
            "Replacing a field must not change the settings it came from",
            enabled.json().getBoolean("has_wiki"),
            Matchers.is(true)
        );
    }

    @Test
    void storesReplacedFieldValue() {
        MatcherAssert.assertThat(
            "Replacing a field must store the new value",
            new Repos.RepoCreate("sample", false)
                .with("has_wiki", JsonValue.TRUE)
                .with("has_wiki", JsonValue.FALSE)
                .json()
                .getBoolean("has_wiki"),
            Matchers.is(false)
        );
    }

    @Test
    void keepsExtraFieldsWhenChangingNamedSettings() {
        MatcherAssert.assertThat(
            "Changing name and description must keep extra fields",
            new Repos.RepoCreate("sample", true)
                .with("has_issues", JsonValue.FALSE)
                .withDescription("renamed project")
                .withName("renamed")
                .json()
                .get("has_issues"),
            Matchers.equalTo(JsonValue.FALSE)
        );
    }
}
