package com.example.eradicator

import com.example.data.model.Quote

object EradicatorEngine {

    fun generateInjectionJs(
        platform: SocialPlatform,
        quote: Quote?,
        isEradicatorActive: Boolean = true
    ): String {
        val quoteText = (quote?.text ?: "Great achievement is usually born of great sacrifice, and is never the result of selfishness.")
            .replace("\\", "\\\\")
            .replace("'", "\\'")
            .replace("\"", "\\\"")
            .replace("\n", " ")

        val quoteAuthor = (quote?.author ?: "Napoleon Hill")
            .replace("\\", "\\\\")
            .replace("'", "\\'")
            .replace("\"", "\\\"")

        val cssRules = when (platform) {
            SocialPlatform.TIKTOK -> """
                /* TikTok Eradication Rules */
                body:not([data-fe-page="search"]):not([data-fe-page="video"]):not([data-fe-page="profile"]) [data-e2e="recommend-list-item-container"],
                body:not([data-fe-page="search"]):not([data-fe-page="video"]):not([data-fe-page="profile"]) div[data-e2e="feed-video"],
                body:not([data-fe-page="search"]):not([data-fe-page="video"]):not([data-fe-page="profile"]) div[class*="DivFeedContainer"],
                body:not([data-fe-page="search"]):not([data-fe-page="video"]):not([data-fe-page="profile"]) div[class*="DivItemContainerV2"],
                body:not([data-fe-page="search"]):not([data-fe-page="video"]):not([data-fe-page="profile"]) div[class*="DivVideoFeed"],
                body:not([data-fe-page="search"]):not([data-fe-page="video"]):not([data-fe-page="profile"]) [data-e2e="explore-item-list"],
                body:not([data-fe-page="search"]):not([data-fe-page="video"]):not([data-fe-page="profile"]) div[class*="DivExploreContainer"] {
                    display: none !important;
                    visibility: hidden !important;
                    height: 0px !important;
                    overflow: hidden !important;
                }
            """.trimIndent()

            SocialPlatform.YOUTUBE -> """
                /* YouTube Eradication Rules */
                body[data-fe-page="home"] ytd-rich-grid-renderer,
                body[data-fe-page="home"] ytm-rich-grid-renderer,
                body[data-fe-page="home"] ytm-single-column-browse-results-renderer #contents,
                body[data-fe-page="home"] #shorts-container,
                ytd-reel-shelf-renderer,
                ytm-reel-shelf-renderer,
                ytm-shorts-lockup-view-model-v2,
                div[tab-identifier="FEshorts"] {
                    display: none !important;
                    visibility: hidden !important;
                }
            """.trimIndent()

            SocialPlatform.INSTAGRAM -> """
                /* Instagram Eradication Rules */
                body[data-fe-page="home"] main > section > div > div > div > article,
                body[data-fe-page="home"] div[role="presentation"] > div > article,
                a[href*="/reels/"],
                a[href*="/explore/"] {
                    display: none !important;
                }
            """.trimIndent()

            SocialPlatform.FACEBOOK -> """
                /* Facebook Eradication Rules */
                body[data-fe-page="home"] [role="feed"],
                body[data-fe-page="home"] div#MNewsFeed,
                body[data-fe-page="home"] div[data-pagelet="Feed"] {
                    display: none !important;
                }
            """.trimIndent()

            SocialPlatform.X_TWITTER -> """
                /* X/Twitter Eradication Rules */
                body[data-fe-page="home"] div[data-testid="primaryColumn"] section {
                    display: none !important;
                }
            """.trimIndent()
        }

        return """
            (function() {
                try {
                    const isActive = $isEradicatorActive;
                    const platformId = '${platform.id}';
                    const currentUrl = window.location.href;
                    
                    // Determine page context so Search and Profiles remain completely functional
                    let pageType = 'home';
                    if (currentUrl.includes('/search') || currentUrl.includes('search_query=') || currentUrl.includes('/explore/tags')) {
                        pageType = 'search';
                    } else if (currentUrl.includes('/video/') || currentUrl.includes('/watch') || currentUrl.includes('/p/')) {
                        pageType = 'video';
                    } else if (currentUrl.includes('/@') || currentUrl.includes('/channel/') || currentUrl.includes('/profile') || currentUrl.includes('/messages')) {
                        pageType = 'profile';
                    }
                    
                    document.body.setAttribute('data-fe-page', pageType);
                    document.body.setAttribute('data-fe-active', isActive ? 'true' : 'false');
                    
                    // Inject or update CSS
                    let styleEl = document.getElementById('fe-eradicator-styles');
                    if (!styleEl) {
                        styleEl = document.createElement('style');
                        styleEl.id = 'fe-eradicator-styles';
                        document.head.appendChild(styleEl);
                    }
                    
                    if (isActive) {
                        styleEl.textContent = `
                            $cssRules
                            
                            #fe-quote-overlay {
                                font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, Helvetica, Arial, sans-serif;
                                margin: 24px auto;
                                padding: 24px 28px;
                                max-width: 640px;
                                background-color: #2B2930;
                                border-radius: 16px;
                                border-left: 5px solid #D0BCFF;
                                border-top: 1px solid #49454F;
                                border-right: 1px solid #49454F;
                                border-bottom: 1px solid #49454F;
                                box-shadow: 0 10px 25px rgba(0, 0, 0, 0.45);
                                color: #E6E1E5;
                                text-align: left;
                                box-sizing: border-box;
                                animation: feFadeIn 0.3s ease-out;
                            }
                            
                            @keyframes feFadeIn {
                                from { opacity: 0; transform: translateY(-8px); }
                                to { opacity: 1; transform: translateY(0); }
                            }
                            
                            #fe-quote-overlay .fe-quote-text {
                                font-size: 17px;
                                line-height: 1.6;
                                font-weight: 500;
                                color: #E6E1E5;
                                margin: 0 0 12px 0;
                            }
                            
                            #fe-quote-overlay .fe-quote-author {
                                font-size: 14px;
                                color: #938F99;
                                font-weight: 400;
                                margin-bottom: 18px;
                            }
                            
                            #fe-quote-overlay .fe-quote-footer {
                                display: flex;
                                align-items: center;
                                justify-content: space-between;
                                border-top: 1px solid #49454F;
                                padding-top: 14px;
                                font-size: 12px;
                                color: #938F99;
                            }
                            
                            #fe-quote-overlay .fe-tag {
                                display: inline-flex;
                                align-items: center;
                                gap: 6px;
                                color: #D0BCFF;
                                font-weight: 600;
                            }

                            #fe-quote-overlay .fe-actions {
                                display: flex;
                                gap: 10px;
                                margin-top: 14px;
                            }

                            #fe-quote-overlay .fe-btn {
                                background: #49454F;
                                border: none;
                                color: #E6E1E5;
                                padding: 8px 16px;
                                border-radius: 20px;
                                font-size: 13px;
                                font-weight: 500;
                                cursor: pointer;
                                transition: background 0.2s;
                            }
                            #fe-quote-overlay .fe-btn:active {
                                background: #D0BCFF;
                                color: #381E72;
                            }
                        `;
                        
                        // Stop any auto-playing recommendation videos on home screen
                        if (pageType === 'home') {
                            document.querySelectorAll('video').forEach(function(v) {
                                try {
                                    v.pause();
                                    v.muted = true;
                                    v.currentTime = 0;
                                } catch (e) {}
                            });
                        }
                        
                        // Inject Quote Container if on home page
                        if (pageType === 'home') {
                            let quoteContainer = document.getElementById('fe-quote-overlay');
                            if (!quoteContainer) {
                                quoteContainer = document.createElement('div');
                                quoteContainer.id = 'fe-quote-overlay';
                                
                                // Insert at appropriate top spot
                                const targetParent = document.querySelector('main') || 
                                                     document.querySelector('#app') || 
                                                     document.querySelector('body');
                                if (targetParent) {
                                    targetParent.insertBefore(quoteContainer, targetParent.firstChild);
                                }
                            }
                            
                            quoteContainer.innerHTML = `
                                <div class="fe-quote-text">"$quoteText"</div>
                                <div class="fe-quote-author">— $quoteAuthor</div>
                                <div class="fe-actions">
                                    <button class="fe-btn" id="fe-search-btn">🔍 Tìm kiếm</button>
                                    <button class="fe-btn" id="fe-inbox-btn">💬 Hộp thư</button>
                                </div>
                                <div class="fe-quote-footer">
                                    <span class="fe-tag">🛡️ Feed Eradicator Active</span>
                                    <span>Tập trung & Chống sao nhãng</span>
                                </div>
                            `;

                            const searchBtn = document.getElementById('fe-search-btn');
                            if (searchBtn) {
                                searchBtn.onclick = function() {
                                    const searchInput = document.querySelector('input[type="search"]') || 
                                                        document.querySelector('[data-e2e="search-box"] input');
                                    if (searchInput) {
                                        searchInput.focus();
                                    } else if (window.AndroidInterface) {
                                        window.AndroidInterface.triggerNativeSearch();
                                    }
                                };
                            }

                            const inboxBtn = document.getElementById('fe-inbox-btn');
                            if (inboxBtn) {
                                inboxBtn.onclick = function() {
                                    if (window.AndroidInterface) {
                                        window.AndroidInterface.navigateToInbox();
                                    }
                                };
                            }
                        } else {
                            const quoteContainer = document.getElementById('fe-quote-overlay');
                            if (quoteContainer) {
                                quoteContainer.remove();
                            }
                        }
                    } else {
                        // Deactivated
                        styleEl.textContent = '';
                        const quoteContainer = document.getElementById('fe-quote-overlay');
                        if (quoteContainer) quoteContainer.remove();
                    }
                } catch(err) {
                    console.error('FeedEradicator Error:', err);
                }
            })();
        """.trimIndent()
    }
}
