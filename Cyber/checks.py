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
def predictvalss(val):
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
	# val="   * Freedom will and must prevail, your tyranny will come to an end, Nicholas. It's looking increasingly likely that blood alone is all that can wash away your sins"

	from sklearn.feature_extraction.text import CountVectorizer,TfidfVectorizer
	count_vector = CountVectorizer(stop_words="english")
	# print(X_tr/ain_data)
	count_vector.fit(X_train_data)


	X_train_data_new=count_vector.transform(X_train_data)

	X_train_data_new.shape
	# print("kkkkkk",x_test_data)
	x_test_data_new=count_vector.transform([val])
	# print(X_train_data_new)
	# print(x_test_data_new)

	predictions=dict()
	print("\n\nEnsemble Classifier")
	print("Please be patient. This may take some time.")
	ess_model = RandomForestClassifier()
	    
	# Train Model
	ess_model.fit(X_train_data_new,Y_train_data)

	        
	 #Test Model
	predictions["EssembleClasification"] = ess_model.predict(x_test_data_new)
	   
	print(predictions["EssembleClasification"])
	if int(predictions["EssembleClasification"][0])==0:
		out="Good"
	elif int(predictions["EssembleClasification"][0])==1:
		out="Bad"
	return out
  #  Calculating Model Accuracy
    
# print("Accuracy = "+str(accuracy_score(y_test_data,predictions["EssembleClasification"])))
 
# import pickle
# filename='rf.sav'
# pickle.dump(ess_model,open(filename,'wb'))

# #predict when user enters an input
# from sklearn.feature_extraction.text import CountVectorizer
# import pandas as pd
# import pickle
# model=pickle.load(open("rf.sav",'rb'))
val="Good"
ss=predictvalss(val)
print(ss)
