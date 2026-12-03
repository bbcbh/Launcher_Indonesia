# Launcher_Doxy_PEP

## Overview
This Java package implements an Individual-Based Model (IBM) to explore STI testing among men who have sex with men (MSM) in Indonesia.

## Maintainer and developers
* Ben Hui; ORCiD ID: [0000-0002-6567-5821](https://orcid.org/0000-0002-6567-5821)

## Project description
This model extends the [Package_ClusterModel](https://github.com/The-Kirby-Institute/Package_ClusterModel) to simulate the effects of STI transmission dynamics across multiple STIs (Bali: HIV, NG, CT and TP; Jakarta: Work in progress)

### Main classes
* Simulation_Indonesia 
  Extends _Simulation_ClusterModelTransmission_ to launch simulations
* Runnable_ClusterModel_Bali
  Extends _Runnable_ClusterModel_MultiTransmission_ with additional fields and overridden methods to model STI transmission among MSM in Bali, Indonesia.     
* Runnable_Map_Generation_Bali
  Generation of contact network used in Bali MSM model
* Runnable_ClusterModel_Bali
  Extends _Runnable_ClusterModel_MultiTransmission_ with additional fields and overridden methods to model STI transmission among MSM in Jakarta, Indonesia. Current work in progress)

Usage information to be updated

## Publication

* To be updated


## Acknowledgments 
This study was supported through a grant from amfAR, The Foundation for AIDS Research with support from the National Institute of Health’s (NIH) National Institute of Allergy and Infectious Diseases, Eunice Kennedy Shriver National Institute of Child Health and Human Development, National Cancer Institute, National Institute of Mental Health, National Institute on Drug Abuse, the National Heart, Lung, and Blood Institute, the National Institute on Alcohol Abuse and Alcoholism, the National Institute of Diabetes and Digestive and Kidney Diseases, and the Fogarty International Center, as part of the International Epidemiology Databases to Evaluate AIDS (IeDEA; U01AI069907). The Kirby Institute is funded by the Australian Government Department of Health and is affiliated with the Faculty of Medicine, University of New South Wales. This publication is the result of funding in whole or in part by the NIH. It is subject to the NIH Public Access Policy. Through acceptance of this federal funding, NIH has been given a right to make this manuscript publicly available in PubMed Central upon the Official Date of Publication, as defined by NIH. The content and views expressed are those of the authors and does not necessarily represent the ofﬁcial views of any of the governments or institutions mentioned above.

This research was produced in whole or part by UNSW Sydney researchers and is subject to the UNSW intellectual property policy. For the purposes of Open Access, the author has applied a Creative Commons Attribution CC-BY public copyright licence to any Author Accepted Manuscript (AAM) version arising from this submission.
