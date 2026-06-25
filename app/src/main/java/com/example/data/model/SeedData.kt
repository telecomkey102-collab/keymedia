package com.example.data.model

object SeedData {
    val defaultArticles = listOf(
        NewsArticle(
            id = "movie_1",
            title = "\"Cosmic Odyssey\" Director Confirms Live-Action Anime Adaptation in Active Development",
            description = "The critically acclaimed sci-fi director announces a groundbreaking collaboration with Tokyo animation houses to bring the legendary cyber-saga to IMAX screens.",
            url = "https://example.com/cosmic-odyssey-liveaction",
            urlToImage = "https://images.unsplash.com/photo-1536440136628-849c177e76a1?w=600&auto=format&fit=crop&q=60",
            publishedAt = "2026-06-25T10:00:00Z",
            content = "During an exclusive keynote at the Tokyo Media Summit, the visionary sci-fi director behind \"Cosmic Odyssey\" shocked fans by announcing a massive live-action feature film adaptation of the cult cyber-thriller anime series. The production is officially in active development, with co-production agreements signed with major animation powerhouses. Industry sources suggest that the project will utilize revolutionary volume stage technology and high-fidelity CGI to faithfully capture the original's dystopian cyberpunk aesthetic. A late 2026 theatrical release is targeted.",
            category = "Movies",
            isTrending = true
        ),
        NewsArticle(
            id = "movie_2",
            title = "How Modern Indie Cinema is Rewriting the Rules of Psychological Horror",
            description = "From slow-burn folk dread to surrealist fever dreams, independent film studios are out-innovating high-budget blockbuster releases.",
            url = "https://example.com/indie-horror-evolution",
            urlToImage = "https://images.unsplash.com/photo-1509281373149-e957c6296406?w=600&auto=format&fit=crop&q=60",
            publishedAt = "2026-06-25T08:30:00Z",
            content = "Psychological horror has entered a vibrant golden age, entirely spearheaded by independent creators. By prioritizing atmosphere, cultural folklore, and character-driven tension over typical jumpscares, micro-budget films are capturing critical praise and viral box-office successes. Directors explain that limiting budgets forces creative risk-taking, resulting in unique audio design, bold color grading, and themes of existential dread that stick with audiences long after the lights turn on.",
            category = "Movies",
            isTrending = false
        ),
        NewsArticle(
            id = "game_1",
            title = "Next-Gen Open-World RPG Breaks Pre-Order Records with Breathtaking Real-Time Physics",
            description = "Set in a sprawling neon cyberpunk metropolis, \"Project Nova\" promises completely interactive environments and AI-driven dynamic NPC behaviors.",
            url = "https://example.com/project-nova-records",
            urlToImage = "https://images.unsplash.com/photo-1538481199705-c710c4e965fc?w=600&auto=format&fit=crop&q=60",
            publishedAt = "2026-06-25T09:15:00Z",
            content = "Pre-orders for \"Project Nova,\" the highly anticipated open-world cyberpunk role-playing game, have reached an unprecedented 15 million copies within weeks. The game showcases a proprietary physics engine where every glass panel, neon light, and item behaves realistically. More impressively, NPCs utilize on-device lightweight language models to hold contextual, completely unscripted conversations with players based on their dynamic in-game reputation.",
            category = "Gaming",
            isTrending = true
        ),
        NewsArticle(
            id = "game_2",
            title = "Retro Revival: Why 16-Bit Handdrawn Metroidvanias Are Dominating Current Storefronts",
            description = "Classic aesthetics make a massive comeback as gamers seek tighter platforming and deep mechanical complexity over raw graphical horsepower.",
            url = "https://example.com/retro-revival-metroidvania",
            urlToImage = "https://images.unsplash.com/photo-1550745165-9bc0b252726f?w=600&auto=format&fit=crop&q=60",
            publishedAt = "2026-06-24T16:45:00Z",
            content = "Steam and console storefront charts reveal an interesting trend: beautifully illustrated pixel-art games are consistently outselling photorealistic blockbusters. Developers attribute this to the timeless appeal of crisp 16-bit controls, brilliant atmospheric synth soundtracks, and tightly balanced level design. Players enjoy the direct, immediate gameplay loop that focuses on skill-based exploration and mechanical mastery rather than endless cutscenes and massive downloads.",
            category = "Gaming",
            isTrending = false
        ),
        NewsArticle(
            id = "music_1",
            title = "Symphony of the Future: Legendary Synth-Wave Producer Announces Global Stadium Tour",
            description = "Combining futuristic laser projections with orchestral synth arrangements, the 2026 tour aims to redefine live electronic music.",
            url = "https://example.com/synthwave-world-tour",
            urlToImage = "https://images.unsplash.com/photo-1514525253161-7a46d19cd819?w=600&auto=format&fit=crop&q=60",
            publishedAt = "2026-06-25T12:00:00Z",
            content = "The pioneer of dark synth-wave music has unveiled plans for a mammoth 45-city world tour starting this fall. Promising an immersive multi-sensory experience, each venue will house a full custom laser canopy synchronized with live modular synthesizers and a guest philharmonic orchestra. Fans can expect reworked live editions of classic tracks, creating a dramatic, retro-futuristic soundscape that bridges classical composition with cybernetic energy.",
            category = "Music",
            isTrending = true
        ),
        NewsArticle(
            id = "music_2",
            title = "The Vinyl Renaissance: How Audio Purists Brought Back Analog Record Collections",
            description = "Vinyl sales outpace digital downloads for the third consecutive year, fueling a major boom for local independent record stores.",
            url = "https://example.com/vinyl-renaissance",
            urlToImage = "https://images.unsplash.com/photo-1484755560695-a4c740285a15?w=600&auto=format&fit=crop&q=60",
            publishedAt = "2026-06-24T10:15:00Z",
            content = "What was once considered a nostalgic relic of the past has officially become a dominant force in modern music commerce. Enthusiasts and younger listeners alike are turning to vinyl records to experience the physical warmth, artistic sleeve designs, and deliberate ritual of listening to an album in full. This massive surge has revitalized independent neighborhood record shops, establishing vinyl as a highly popular premium collectible medium.",
            category = "Music",
            isTrending = false
        ),
        NewsArticle(
            id = "streaming_1",
            title = "Streaming Giant Greenlights Highly-Anticipated High-Fantasy Novel Prequel Series",
            description = "With a record-breaking production budget, the series will dive deep into the mythic histories of the continent's ancient sorcerers.",
            url = "https://example.com/fantasy-prequel-greenlight",
            urlToImage = "https://images.unsplash.com/photo-1522869635100-9f4c5e86aa37?w=600&auto=format&fit=crop&q=60",
            publishedAt = "2026-06-25T11:00:00Z",
            content = "A leading subscription streaming service has officially given a 10-episode straight-to-series order for a prequel series based on the bestselling high-fantasy franchise \"The Arcane Lore.\" Filming is set to begin in remote parts of New Zealand and Iceland next month. The budget is rumored to exceed $20 million per episode, ensuring top-tier visual effects and grand medieval world-building that will tell the origin story of the mystical sorcerer covenants.",
            category = "Streaming",
            isTrending = true
        ),
        NewsArticle(
            id = "streaming_2",
            title = "The Rise of Interactive Docuseries: Why Audiences Want to Control the Story",
            description = "New branching-narrative technology allows streaming viewers to make critical choices, changing documentary outcomes in real-time.",
            url = "https://example.com/interactive-docuseries-future",
            urlToImage = "https://images.unsplash.com/photo-1593305841991-05c297ba4575?w=600&auto=format&fit=crop&q=60",
            publishedAt = "2026-06-24T06:00:00Z",
            content = "Interactive television is breaking out of niche gaming bounds and entering main-stage documentary filmmaking. A newly debuted true-crime investigative series lets viewers decide which witnesses to interview first, which forensic files to cross-examine, and what final conclusions to recommend. Early user telemetry reveals that viewers spend three times longer engaging with branching documentaries compared to standard linear content.",
            category = "Streaming",
            isTrending = false
        ),
        NewsArticle(
            id = "anime_1",
            title = "Global Anime Sensation Confirms Movie Sequel Releasing Worldwide in Late 2026",
            description = "Following a stellar season finale, the animation studio reveals an epic cinematic continuation that adapts the fan-favorite \"Celestial War\" arc.",
            url = "https://example.com/celestial-war-movie",
            urlToImage = "https://images.unsplash.com/photo-1607604276583-eef5d076aa5f?w=600&auto=format&fit=crop&q=60",
            publishedAt = "2026-06-24T22:00:00Z",
            content = "Following weeks of viral fan speculation, the official social channels for \"Starbound Vanguard\" announced that a full-length theatrical film is officially in production. The film will serve as a direct sequel to the highly rated second season, adapting the intense and emotional \"Celestial War\" saga. The lead director promised that the movie will feature the most fluid, visually stunning fight choreography in the studio's history, optimized specifically for global theatrical formats.",
            category = "Anime",
            isTrending = true
        ),
        NewsArticle(
            id = "anime_2",
            title = "How Classic Hand-Drawn Anime Art is Surviving the Digital CGI Revolution",
            description = "Despite a massive industry shift toward 3D modeling, legendary directors continue to advocate for hand-painted celluloid styles.",
            url = "https://example.com/hand-drawn-anime-art",
            urlToImage = "https://images.unsplash.com/photo-1578632767115-351597cf2477?w=600&auto=format&fit=crop&q=60",
            publishedAt = "2026-06-24T14:30:00Z",
            content = "While the ease and speed of computer-generated imagery (CGI) have transformed many animation studios, a passionate group of classical artists is keeping the traditional hand-drawn anime lineage alive. Using ink, custom watercolor brushes, and hand-painted physical background sheets, these creators achieve a unique, emotional, and warm visual signature that 3D renders struggle to replicate. Fans are showing deep support, with crowd-funded hand-drawn projects setting new funding records.",
            category = "Anime",
            isTrending = false
        )
    )
}
