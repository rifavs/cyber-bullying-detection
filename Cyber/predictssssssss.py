import pandas as pd
import numpy as np
import matplotlib.pyplot as plt
import pickle
# from sklearn import svm ,datasets
from sklearn.model_selection import train_test_split
from sklearn.ensemble import RandomForestClassifier
from sklearn import metrics 
from sklearn.metrics import accuracy_score
#import seaborn as sns
#%matplotlib inline
#%config InlineBackend.figure_format = 'retina'
#import warnings
df= pd.read_csv("Fulldata.csv")
df = df.dropna(axis = 0)

df.shape
df.head()
df=df[["Text","oh_label"]]
df.head()
df.oh_label.value_counts()


from sklearn.model_selection import train_test_split
X_train_data,x_test_data,Y_train_data,y_test_data=train_test_split(df["Text"],df["oh_label"],test_size=0.1)

Y_train_data.head()

X_train_data.head()
# print("hai")
# print(type(x_test_data))
val="Haiiiiiiiiiiiiiiiii"

from sklearn.feature_extraction.text import CountVectorizer,TfidfVectorizer
count_vector = CountVectorizer(stop_words="english")
# print(X_tr/ain_data)
count_vector.fit(X_train_data)





x_test_data_new=count_vector.transform([val])

predictions=dict()
model = RandomForestClassifier()
# save the model to disk
filename = 'rf.sav'
val="Haiiiiii"




# load the model from disk
model = pickle.load(open(filename, 'rb'))
# result = loaded_model.score(X_test, Y_test)


predictions["EssembleClasification"] = model.predict(x_test_data_new)
   
print(predictions["EssembleClasification"])