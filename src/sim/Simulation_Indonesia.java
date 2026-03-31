package sim;

import java.io.IOException;
import java.util.Properties;

import population.Population_Bridging;
import util.PropValUtils;

public class Simulation_Indonesia extends Simulation_ClusterModelTransmission {
	
	public static final String PROP_SEED_FILE_PATH = "PROP_SEED_FILE_PATH";
	

	public static void main(String[] args) throws IOException, InterruptedException {
		final String USAGE_INFO = String.format(
				"Usage: java %s - PROP_FILE_DIRECTORY "
						+ "<-export_skip_backup> <-printProgress> <-seedMap=SEED_MAP>\n",
				Simulation_Indonesia.class.getName());
		if (args.length < 1) {
			System.out.println(USAGE_INFO);
			System.exit(0);
		} else {
			Simulation_ClusterModelTransmission.launch(args, new Simulation_Indonesia());
		}
	}

	@Override
	public Abstract_Runnable_ClusterModel_Transmission generateDefaultRunnable(long cMap_seed, long sim_seed,
			Properties loadedProperties) {

		int num_snap = 1;
		int num_time_steps_per_snap = 1;
		int[] pop_composition = new int[] { 1000 };

		if (loadedProperties.containsKey(SimulationInterface.PROP_NAME[SimulationInterface.PROP_NUM_SNAP])) {
			num_snap = Integer.parseInt(
					loadedProperties.getProperty(SimulationInterface.PROP_NAME[SimulationInterface.PROP_NUM_SNAP]));
		}
		if (loadedProperties.containsKey(SimulationInterface.PROP_NAME[SimulationInterface.PROP_SNAP_FREQ])) {
			num_time_steps_per_snap = Integer.parseInt(
					loadedProperties.getProperty(SimulationInterface.PROP_NAME[SimulationInterface.PROP_SNAP_FREQ]));
		}
		String popCompositionKey = POP_PROP_INIT_PREFIX + Integer.toString(Population_Bridging.FIELD_POP_COMPOSITION);
		if (loadedProperties.containsKey(popCompositionKey)) {
			pop_composition = (int[]) PropValUtils.propStrToObject(loadedProperties.getProperty(popCompositionKey),
					int[].class);
		}

		String popType = (String) loadedProperties
				.get(SimulationInterface.PROP_NAME[SimulationInterface.PROP_POP_TYPE]);
		
		if (preGenSeedFile != null) {
			loadedProperties.put(PROP_SEED_FILE_PATH, preGenSeedFile.getAbsolutePath());
		}

		if (Runnable_ClusterModel_Bali.PROP_TYPE_PATTERN.matcher(popType).matches()) {
			return new Runnable_ClusterModel_Bali(cMap_seed, sim_seed, pop_composition,
					baseContactMapMapping.get(cMap_seed), num_time_steps_per_snap, num_snap);
		} else if (Runnable_ClusterModel_Jakarta.PROP_TYPE_PATTERN.matcher(popType).matches()) {
			return new Runnable_ClusterModel_Jakarta(cMap_seed, sim_seed, loadedProperties);
		} else {
			return null;
		}

	}

}
