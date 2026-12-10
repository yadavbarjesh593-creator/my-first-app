package com.pixprompt.free.data

import androidx.compose.ui.graphics.Color

object PromptLibrary {

    private val violet = Color(0xFF7C3AED)
    private val pink = Color(0xFFEC4899)
    private val cyan = Color(0xFF22D3EE)
    private val amber = Color(0xFFF59E0B)
    private val emerald = Color(0xFF10B981)
    private val indigo = Color(0xFF4F46E5)
    private val rose = Color(0xFFF43F5E)
    private val slate = Color(0xFF334155)

    val categories = listOf(
        "Trending", "India", "Fashion", "Travel",
        "Portrait", "Product", "Food", "Cinematic", "Anime", "Night"
    )

    val all: List<Prompt> = listOf(
        Prompt(
            id = "p01",
            title = "Golden Hour Street Portrait",
            text = "Candid street portrait of a young woman in a mustard kurta, golden hour backlight, 85mm lens, shallow depth of field, warm film grain, natural bokeh, photorealistic, 4k",
            category = "Trending",
            tags = listOf("portrait", "street", "film", "golden hour"),
            gradient = listOf(amber, rose)
        ),
        Prompt(
            id = "p02",
            title = "Neon Rain City",
            text = "Cinematic night shot of a rain soaked city street, neon signage reflecting in puddles, purple and cyan colour grade, anamorphic lens flare, 35mm, moody, ultra detailed",
            category = "Trending",
            tags = listOf("city", "night", "neon", "cinematic"),
            gradient = listOf(indigo, cyan)
        ),
        Prompt(
            id = "p03",
            title = "Pastel Dream Editorial",
            text = "Pastel pink and lilac studio set, model in flowing organza, soft diffusion filter, dreamy glow, fashion editorial, airy minimal composition",
            category = "Trending",
            tags = listOf("fashion", "studio", "pastel", "editorial"),
            gradient = listOf(pink, Color(0xFFA78BFA))
        ),
        Prompt(
            id = "p04",
            title = "Royal Rajasthan Courtyard",
            text = "Editorial photo of a woman in a mirror work lehenga standing in a sandstone haveli courtyard, soft window light, rich jewel tones, medium format, hyper detailed fabric texture",
            category = "India",
            tags = listOf("india", "rajasthan", "traditional", "editorial"),
            gradient = listOf(Color(0xFFB45309), rose)
        ),
        Prompt(
            id = "p05",
            title = "Himalayan Dawn Trek",
            text = "Wide landscape of Himalayan peaks at sunrise, layers of mist, warm alpenglow on snow, a lone trekker silhouette in the foreground, 16mm, high dynamic range",
            category = "India",
            tags = listOf("india", "mountain", "landscape", "sunrise"),
            gradient = listOf(cyan, indigo)
        ),
        Prompt(
            id = "p06",
            title = "Monsoon Village Portrait",
            text = "Portrait of a child holding a banana leaf as an umbrella in monsoon rain, village background, warm earthy tones, documentary photography, 35mm",
            category = "India",
            tags = listOf("india", "monsoon", "portrait", "documentary"),
            gradient = listOf(emerald, slate)
        ),
        Prompt(
            id = "p07",
            title = "Vogue Studio Power Look",
            text = "High fashion studio portrait, sharp tailored blazer, single beauty dish light, charcoal backdrop, confident editorial pose, glossy skin, catchlights, 100mm, magazine cover quality",
            category = "Fashion",
            tags = listOf("fashion", "studio", "portrait", "magazine"),
            gradient = listOf(slate, pink)
        ),
        Prompt(
            id = "p08",
            title = "Sneaker Drop Product Shot",
            text = "Product shot of a white sneaker floating above a concrete pedestal, hard rim light, light smoke haze, cyan gradient backdrop, commercial advertising, crisp shadows",
            category = "Fashion",
            tags = listOf("product", "sneaker", "advertising", "commercial"),
            gradient = listOf(cyan, Color(0xFF0EA5E9))
        ),
        Prompt(
            id = "p09",
            title = "Santorini Blue Hour",
            text = "Whitewashed Greek alley at blue hour, bougainvillea, warm window glow, cobblestone path leading to the sea, 24mm, travel editorial, rich contrast",
            category = "Travel",
            tags = listOf("travel", "greece", "blue hour", "architecture"),
            gradient = listOf(Color(0xFF2563EB), cyan)
        ),
        Prompt(
            id = "p10",
            title = "Kyoto Lantern Street",
            text = "Narrow Kyoto street at dusk, paper lanterns glowing, light rain, wet stone reflections, muted teal and amber palette, cinematic wide shot",
            category = "Travel",
            tags = listOf("travel", "japan", "night", "cinematic"),
            gradient = listOf(Color(0xFF0F766E), amber)
        ),
        Prompt(
            id = "p11",
            title = "Soft Window Self Portrait",
            text = "Close up portrait beside a large window, soft north light, freckles visible, natural skin texture, 50mm at f/1.4, neutral background, honest documentary feel",
            category = "Portrait",
            tags = listOf("portrait", "natural light", "skin", "50mm"),
            gradient = listOf(Color(0xFF9F7AEA), pink)
        ),
        Prompt(
            id = "p12",
            title = "Black and White Character Study",
            text = "High contrast black and white portrait of an older farmer, deep wrinkles, dramatic side light, medium format film look, Tri-X grain, timeless",
            category = "Portrait",
            tags = listOf("portrait", "black and white", "film", "character"),
            gradient = listOf(slate, Color(0xFF94A3B8))
        ),
        Prompt(
            id = "p13",
            title = "Clean LinkedIn Headshot",
            text = "Professional headshot on a soft grey backdrop, even beauty lighting, navy blazer, friendly expression, 85mm, sharp eyes, corporate profile ready",
            category = "Portrait",
            tags = listOf("portrait", "headshot", "corporate", "professional"),
            gradient = listOf(indigo, cyan)
        ),
        Prompt(
            id = "p14",
            title = "Minimal Skincare Hero",
            text = "Matte cosmetic bottle on a beige plinth, soft gradient shadow, pastel background, dewy highlights, clean minimal product photography, 8k",
            category = "Product",
            tags = listOf("product", "skincare", "minimal", "studio"),
            gradient = listOf(Color(0xFFFBCFE8), Color(0xFFFDE68A))
        ),
        Prompt(
            id = "p15",
            title = "Tech Gadget Macro",
            text = "Macro shot of wireless earbuds on brushed aluminium, cool blue rim light, dark background, reflective surface, premium tech advertising",
            category = "Product",
            tags = listOf("product", "tech", "macro", "advertising"),
            gradient = listOf(Color(0xFF1E293B), Color(0xFF3B82F6))
        ),
        Prompt(
            id = "p16",
            title = "Cheesy Burger Close Up",
            text = "Extreme close up of a smash burger, melted cheese pull, toasted brioche bun, steam rising, warm side light, dark moody backdrop, food advertising",
            category = "Food",
            tags = listOf("food", "burger", "advertising", "moody"),
            gradient = listOf(Color(0xFFB91C1C), amber)
        ),
        Prompt(
            id = "p17",
            title = "Iced Coffee Summer Light",
            text = "Iced coffee in a tall glass with condensation, sunlight through leaves making dappled shadows on a wooden table, fresh and airy, 50mm",
            category = "Food",
            tags = listOf("food", "coffee", "summer", "lifestyle"),
            gradient = listOf(Color(0xFF92400E), Color(0xFFFCD34D))
        ),
        Prompt(
            id = "p18",
            title = "Mithai Flat Lay",
            text = "Overhead flat lay of Indian mithai like kaju katli, gulab jamun and jalebi on a dark slate surface with marigold petals, soft diffused studio light, food photography, macro detail",
            category = "Food",
            tags = listOf("food", "india", "mithai", "flat lay"),
            gradient = listOf(Color(0xFF7C2D12), Color(0xFFF59E0B))
        ),
        Prompt(
            id = "p19",
            title = "Desert Chase Frame",
            text = "Cinematic still of a dust covered jeep racing across a salt desert, low angle, long lens compression, orange and teal grade, 2.39:1 framing",
            category = "Cinematic",
            tags = listOf("cinematic", "desert", "action", "teal orange"),
            gradient = listOf(Color(0xFFEA580C), Color(0xFF0F766E))
        ),
        Prompt(
            id = "p20",
            title = "Rain Window Monologue",
            text = "Cinematic close up of a man staring through a rain streaked window at night, bokeh city lights, cool blue grade, emotional, shallow focus",
            category = "Cinematic",
            tags = listOf("cinematic", "night", "mood", "bokeh"),
            gradient = listOf(Color(0xFF1E3A8A), Color(0xFF60A5FA))
        ),
        Prompt(
            id = "p21",
            title = "Ghibli Village Morning",
            text = "Hand painted anime style village at sunrise, rolling green hills, warm light, soft clouds, studio quality background art, nostalgic mood",
            category = "Anime",
            tags = listOf("anime", "landscape", "warm", "ghibli"),
            gradient = listOf(emerald, Color(0xFFFDE047))
        ),
        Prompt(
            id = "p22",
            title = "Cyber Samurai Poster",
            text = "Anime cyber samurai standing in neon rain, glowing katana, purple and pink palette, dynamic pose, detailed line art, poster composition",
            category = "Anime",
            tags = listOf("anime", "cyberpunk", "neon", "poster"),
            gradient = listOf(Color(0xFF7C3AED), Color(0xFFEC4899))
        ),
        Prompt(
            id = "p23",
            title = "Long Exposure Traffic",
            text = "Long exposure of city traffic at night from a rooftop, light trails, skyline bokeh, tripod steady, deep blues with warm streaks",
            category = "Night",
            tags = listOf("night", "city", "long exposure", "lights"),
            gradient = listOf(Color(0xFF111827), Color(0xFF6366F1))
        ),
        Prompt(
            id = "p24",
            title = "Milky Way Over The Lake",
            text = "Astrophotography of the Milky Way over a still Himalayan lake, star reflections, 20 second exposure, warm tent glow in the foreground, ultra wide",
            category = "Night",
            tags = listOf("night", "stars", "landscape", "astrophotography"),
            gradient = listOf(Color(0xFF0B1026), violet)
        )
    )

    fun byCategory(category: String?): List<Prompt> =
        if (category == null || category == "All") all else all.filter { it.category == category }

    fun search(query: String): List<Prompt> {
        val q = query.trim().lowercase()
        if (q.isEmpty()) return emptyList()
        return all.filter { prompt ->
            prompt.title.lowercase().contains(q) ||
                prompt.text.lowercase().contains(q) ||
                prompt.category.lowercase().contains(q) ||
                prompt.tags.any { it.contains(q) }
        }
    }
}
