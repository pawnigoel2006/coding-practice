movies = [
    {"name": "3 Idiots", "genre": "Comedy", "rating": 8.4},
    {"name": "Dangal", "genre": "Drama", "rating": 8.3},
    {"name": "Drishyam", "genre": "Thriller", "rating": 8.2},
    {"name": "Zindagi Na Milegi Dobara", "genre": "Drama", "rating": 8.2},
    {"name": "Bhool Bhulaiyaa", "genre": "Horror", "rating": 7.4},
    {"name": "Taare Zameen Par", "genre": "Drama", "rating": 8.3},
    {"name": "Andhadhun", "genre": "Thriller", "rating": 8.2},
    {"name": "Chhichhore", "genre": "Comedy", "rating": 8.3},
    {"name": "Stree", "genre": "Horror", "rating": 7.5},
    {"name": "War", "genre": "Action", "rating": 6.5},
    {"name": "Pathaan", "genre": "Action", "rating": 5.8},
    {"name": "Queen", "genre": "Comedy", "rating": 8.1},
    {"name": "Shershaah", "genre": "Romance", "rating": 8.3},
    {"name": "Yeh Jawaani Hai Deewani", "genre": "Romance", "rating": 7.2},
    {"name": "Interstellar", "genre": "Sci-Fi", "rating": 8.7},
    {"name": "Inception", "genre": "Sci-Fi", "rating": 8.8},
    {"name": "The Conjuring", "genre": "Horror", "rating": 7.5},
    {"name": "John Wick", "genre": "Action", "rating": 7.4},
    {"name": "The Dark Knight", "genre": "Action", "rating": 9.0},
    {"name": "The Notebook", "genre": "Romance", "rating": 7.8}
]
favourites=[]
def view_genres():
    genres=[]
    for movie in movies:
        if movie["genre"] not in genres:
            genres.append(movie["genre"])
    print("Available Genres:")
    i=1
    for genre in genres:
        print(f"{i}. {genre}")
        i+=1

def recommend_movies():
    recommend_movie = []
    fav_genre = input("Enter the genre which you want to watch: ")
    try:
        min_rating = float(input("Enter minimum rating (0-10): "))
    except ValueError:
        print("Invalid rating! Please enter a number.")
        return
    if min_rating < 0 or min_rating > 10:
        print("Rating must be between 0 and 10.")
        return
    for movie in movies:
        if (fav_genre.lower() == movie["genre"].lower() and movie["rating"] >= min_rating):
            recommend_movie.append(movie)
    if not recommend_movie:
        print("No movies found for this genre and rating.")
    else:
        sorted_movies = sorted(recommend_movie,key=lambda x: x["rating"],reverse=True)
        print("Recommended Movies:")
        for movie in sorted_movies:
            print(f"{movie['name']} - {movie['rating']}")

def search_movie():
    movie_name=input("Enter the movie name which you want to search:")
    found=False
    for movie in movies:
        if movie_name.lower()==movie["name"].lower():
            print(f"Movie Found:{movie['name']}-{movie['genre']}-{movie['rating']}")
            found=True
    if not found:
        print("Movie not found.")

def add_movie_fav():
    movie_name=input("Enter the movie name which you want to add in favourites:")
    found=False
    for movie in movies:
        if movie_name.lower()==movie["name"].lower():
            found=True
            if movie not in favourites:
                favourites.append(movie)
                print(f"{movie['name']} has been added to your favourites.")
            else:
                print(f"{movie['name']} is already in your favourites.")
            break
    if not found:
        print("Movie not found.")

def view_fav():
    if not favourites:
        print("Your favourite list is empty.")
    else:
        print("Your favourite movies are:")
        for movie in favourites:
            print(f"- {movie['name']} ({movie['genre']}) - Rating: {movie['rating']}")

def remove_movie_fav():
    movie_name=input("Enter the movie name which you want to remove from favourites:")
    found=False
    for movie in favourites:
        if movie_name.lower()==movie["name"].lower():
            favourites.remove(movie)
            print(f"{movie['name']} has been removed from your favourites.")
            found=True
            break
    if not found:
        print("Movie not found in your favourites.")
 
while True:
    print("----- Welcome to Movie Recomendation System!! -----")
    print("1. View Available Genres")
    print("2. Get Movie Recommendations")
    print("3. Search for a Movie")
    print("4. Add Movie to Favourites")
    print("5. View Favourite Movies")
    print("6. Remove Movie from Favourites")
    print("7. Exit")
    try:
        choice=int(input("Enter the choice:"))
    except ValueError:
        print("Invalid input! Please enter a valid number.")
        continue
    if choice < 1 or choice > 7:
        print("Invalid choice! Please select between 1 and 7.")
        continue
    if choice==1:
        view_genres()
    elif choice==2:
        recommend_movies()
    elif choice==3:
        search_movie()
    elif choice==4:
        add_movie_fav()
    elif choice==5:
        view_fav()
    elif choice==6:
        remove_movie_fav()
    elif choice==7:
        print("Thank you for using Movie Recommendation System!!")
        break