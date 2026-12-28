import pandas as pd
from sklearn.ensemble import RandomForestClassifier
from sklearn.model_selection import train_test_split


from keras.models import model_from_json
import numpy
from nltk.tokenize import sent_tokenize, word_tokenize
from nltk.stem.lancaster import LancasterStemmer
import os
from keras import backend as K


def predicts(cc):
    

    with open('lexicon_dictionary.txt', 'r') as myfile:
        lexicon_dictionary = myfile.read()
    lexicon_dictionary = lexicon_dictionary.split('\n')
    a = 0

    for x in lexicon_dictionary :
        lexicon_dictionary[a] = x.split(' ')
        a = a + 1
    
    # with open('sentences.txt', 'r') as myfile:
    #     sen = myfile.read()
    # print(sen)
    sentences = sent_tokenize(cc)
    print(sentences)
    
    if not os.path.isfile('featureVectorForSentence.csv'):
        open('featureVectorForSentence.csv' , 'w')   
    with open('featureVectorForSentence.csv', 'w') as featuresFile:
            featuresFile.write('')
    
    s = LancasterStemmer()
    unwantedWordes = ['the' , 'a', 'is' , 'was' , 'are',
                    'were' , 'to', 'at', 'i' , 'my',
                    'on' , 'me'  , 'of' , '.' , 'in' ,
                    'that' , 'he' , 'she' , 'it' , 'by']
    for i in range(0, a - 1): 
        lexicon_dictionary[i][0] = s.stem(lexicon_dictionary[i][0])
    
    for x in sentences:
        featureVector = [0, 0, 0, 0, 0, 0, 0, 0, 0, 0]
        words = word_tokenize(x)
        for y in words :
            y = s.stem(y)
            y = y.lower()
            if y in unwantedWordes != -1:
                continue
            for i in range(0, a - 1): 
                if y == lexicon_dictionary[i][0]:
                    for j in range(0, 10):
                        featureVector[j] = featureVector[j] + int (lexicon_dictionary[i][j + 1])
                    break
        # write this feature vector to featureVectors File
        for k in range (0, 9):
            with open('featureVectorForSentence.csv', 'a') as featuresFile:
                featuresFile.write(str(featureVector[k]) + ',')
        with open('featureVectorForSentence.csv', 'a') as featuresFile:
            featuresFile.write(str(featureVector[9]) + '\n')
    # to avoid one Sentence Error
    for k in range (0, 9):
        with open('featureVectorForSentence.csv', 'a') as featuresFile:
                featuresFile.write(str(featureVector[k]) + ',')
    with open('featureVectorForSentence.csv', 'a') as featuresFile:
        featuresFile.write(str(featureVector[9]) + '\n')
        
    
    dataset = numpy.loadtxt("featureVectorForSentence.csv", delimiter=",")
    X = dataset[ :-1, :]


    # Load the dataset from CSV file
    data = pd.read_csv('featurevectors.csv')

    # Split the dataset into training and testing sets
    X_train, X_test, y_train, y_test = train_test_split(data.drop(data.columns[-1], axis=1), data[data.columns[-1]], test_size=0.3, random_state=42)

    # Create a random forest classifier with 100 trees
    rf = RandomForestClassifier(n_estimators=100)

    # Train the classifier on the training set
    rf.fit(X_train, y_train)


    # Make predictions on the testing set
    predictions = rf.predict(X_test)

    # Evaluate the accuracy of the classifier
    accuracy = rf.score(X_test, y_test)
    print("Accuracy: ", accuracy)


    # vals=[[0,3,0,0,2,0,2,0,1,2]]
    predictions = rf.predict(X)
    print(predictions)

    return predictions

# predicts("Ones dignity may be assaulted, vandalized and cruelly mocked, but it can never be taken away unless it is surrendered.")