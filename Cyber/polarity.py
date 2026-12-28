import nltk
from nltk.sentiment import SentimentIntensityAnalyzer

def detect_bullying(cmt):
    # Initialize the VADER sentiment analysis model
    sia = SentimentIntensityAnalyzer()

    # Get the sentiment score for the text
    sentiment = sia.polarity_scores(cmt)

    # Determine if the text is negative based on the sentiment score
    if sentiment['neg'] > sentiment['pos'] and sentiment['neg'] > sentiment['neu']:
        result=1
    else:
        result=0
    return result

# out=detect_bullying("You are a bad guy")
# print(out)
