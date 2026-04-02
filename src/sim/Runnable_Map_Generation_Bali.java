package sim;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Runnable_Map_Generation_Bali implements Runnable {

	File propFile;
	long seed;

	// As defined in Karang et al. doi:10.53638/phpma.2017.v5.i1.p15
	private static final int NETWORK_DENSITY_LVL_3 = 3; // at least 3 sexual relations,
	private static final int NETWORK_DENSITY_LVL_4 = NETWORK_DENSITY_LVL_3 + 1; // at least 4 sexual relations with one
																				// common partner
	private static final int NETWORK_DENSITY_LVL_5 = NETWORK_DENSITY_LVL_4 + 1; // at least 5 sexual relations and 2
																				// common partners
	private static final int NETWORK_DENSITY_LVL_6 = NETWORK_DENSITY_LVL_5 + 1; // at least 6 sexual relations where at
																				// least 2 common partners
	// also has partnership

	private static final int[] N_PER_LVL = new int[] { 99, 20, 5, 1 };

	public Runnable_Map_Generation_Bali(File propFile, long seed) {
		super();
		this.propFile = propFile;
		this.seed = seed;
	}

	@Override
	public void run() {

		Properties loadedPropertiesProp = new Properties();
		// Reading of PROP file
		FileInputStream fIS;
		try {
			fIS = new FileInputStream(propFile);

			loadedPropertiesProp.loadFromXML(fIS);
			fIS.close();
			System.out.println(String.format("Properties file <%s> loaded.", propFile.getAbsolutePath()));

		} catch (IOException e) {
			e.printStackTrace();
			System.exit(-1);
		}

		if (!loadedPropertiesProp.isEmpty()) {
			
			// TODO: To be implemented

		}
	}

}
