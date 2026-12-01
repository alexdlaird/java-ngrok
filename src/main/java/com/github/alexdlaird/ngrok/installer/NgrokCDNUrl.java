// SPDX-License-Identifier: MIT

package com.github.alexdlaird.ngrok.installer;

/**
 * An interface for getting <code>ngrok</code> download URLs.
 */
public interface NgrokCDNUrl {

    /**
     * Get the download URL.
     */
    String getUrl();
}
