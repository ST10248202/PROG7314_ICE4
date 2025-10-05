# CheapShark Deals App

This is a simple Android app built in **Kotlin** using **Retrofit** and **OkHttp** to consume the [CheapShark API](https://apidocs.cheapshark.com/).

## Why CheapShark API?
I chose CheapShark because:
- It is **free** and requires **no API key** setup.
- It provides **useful data** about discounted PC games from multiple stores.
- The API responses are **simple JSON** objects, easy to parse with Retrofit.
- Many users are interested in finding cheap games, so an app showing the best deals is relevant and practical.

## App Features
- Fetches a list of game deals from the CheapShark API.
- Displays game title, normal price, and sale price.
- Uses **Retrofit** for networking and **OkHttp** under the hood.
- Keeps the UI minimal for demonstration purposes.

## Tools & Libraries
- [Retrofit](https://square.github.io/retrofit/)
- [OkHttp](https://square.github.io/okhttp/)
- [CheapShark API](https://apidocs.cheapshark.com/)
- Kotlin, Android Studio
