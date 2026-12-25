package com.performetriks.performator.base;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashSet;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.performetriks.performator.distribute.PFRAgentPool;
import com.xresch.hsr.base.HSRConfig;
import com.xresch.xrutils.data.XRParam;
import com.xresch.xrutils.data.XRParam.XRParamType;
import com.xresch.xrutils.data.XRParamList;
import com.xresch.xrutils.data.XRValue;

/**************************************************************************************************************
 * The configuration class for the Performator framework.
 * 
 * @author Reto Scheiwiller, (c) Copyright 2025
 * @license EPL-License
 * 
 **************************************************************************************************************/
public class PFRConfig {
	
	
	private static Mode executionMode = Mode.AUTO;
	
	private static int instancePort = 9876;
	//private static Duration timeoutAgentReset = Duration.ofMinutes(5);
	
	private static PFRAgentPool agentPool = null;
	private static PFRAgentPool dataAgentPool = null;
	private static int agentAmount = 0;  // 0 or smaller is use all agents
	private static HashSet<String> agentTags = new HashSet<>();  // filter agents by these tags
	private static HashSet<String> dataAgentTags = new HashSet<>();  // filter agents by these tags
	
	private static XRParamList paramList = new XRParamList();  // filter agents by these tags
	
	/**********************************************************************************
	 * Mode Enumeration
	 * Modes define how a Performator jar-file is executed and what it should do.
	 **********************************************************************************/
	public enum Mode {
		  AUTO("Executes either locally, or on agents if agents are defined.")
		, LOCAL("Execute test locally, does not execute anything on agents. Useful for development.")
		, AGENT("Start the performator.jar as an agent.")
		, AGENTBORNE("Mode used by agents to execute a jar file. Remote will remove all HSRReporters and reports data to the controller instead.")
		, INFO("Mode that prints information as JSON regarding the test jar file.")
		;
		
		private static HashSet<String> names = new HashSet<>();
		static {
			for(Mode mode : Mode.values()) { names.add(mode.name()); }
		}
		
		private String description;
		
		private Mode(String description) {
			this.description = description;
		}
		
		public String description() { return description; }

		public static boolean has(String value) { return names.contains(value); }
	
	}
	
	/**********************************************************************************
	 * <b>Scope:</b> Global<br>
	 * Set the execution mode.
	 **********************************************************************************/
	protected static void executionMode(Mode mode) {
		
		if(mode == null) { return; }
		
		executionMode = mode;
		
	}
	
	/**********************************************************************************
	 * <b>Scope:</b> Global<br>
	 * Returns the execution mode.
	 **********************************************************************************/
	public static Mode executionMode() {
		return executionMode;
	}
	
	/**********************************************************************************
	 * <b>Scope:</b> Global<br>
	 * Set the port of this instance when used as a controller or an agent.
	 **********************************************************************************/
	public static void port(int port) {
		instancePort = port;
	}
	
	/**********************************************************************************
	 * <b>Scope:</b> Global<br>
	 * 
	 * Get the port of this instance.
	 * 
	 * @return port
	 **********************************************************************************/
	public static int port() {
		return instancePort;
	}
	
	/**********************************************************************************
	 * <b>Scope:</b> Global<br>
	 * 
	 * The amount of time an agent that is executing a test should try to reconnect to 
	 * the controller until it considers the controller terminated.
	 * This is useful to reset agents and not let them be blocked for a long time.
	 **********************************************************************************/
	// TODO
//	public static void timeoutAgentReset(Duration timeout) {
//		timeoutAgentReset = timeout;
//	}

	

	/**********************************************************************************
	 * <b>Scope:</b> Global<br>
	 * 
	 * Adds the list of parameters as HSR Report Properties.
	 * 
	 **********************************************************************************/
	public static void paramsRegisterAsReportProperties() {
		
		for(XRParam param : paramList.paramsMap().values()) {
			HSRConfig.addProperty("[Param] "+param.name(), param.valueAsString() );
		}
		
	}
	
	/**********************************************************************************
	 * <b>Scope:</b> Global<br>
	 * 
	 * Adds the list of parameters as HSR Report Properties.
	 * 
	 **********************************************************************************/
	public static void paramsPrintToConsole() {
		paramList.printToConsole();
	}
	
	/**********************************************************************************
	 * <b>Scope:</b> Global<br>
	 * 
	 * Adds a parameter to the parameter list.
	 * 
	 **********************************************************************************/
	public static void addParam(XRParam param) {
		paramList.addParam(param);
	}
	
	/******************************************************************************************************
	 * Add a XRParam to the configuration. Does nothing if the input is null.
	 * 
	 * @param type of the param
	 * @param name of the param
	 * @param defaultValue for the param
	 * @param description of the param
	 * @return the created parameter
	 ******************************************************************************************************/
	public static XRParam addParam(XRParamType type, String name, XRValue defaultValue, String description) {
		return paramList.addParam(type, name, defaultValue, description);
	}
	
	/******************************************************************************************************
	 * Add a XRParam to the configuration. Does nothing if the input is null.
	 * 
	 * @param type of the param
	 * @param name of the param
	 * @param defaultValue for the param
	 * @param description of the param
	 * @return the created parameter
	 ******************************************************************************************************/
	public static XRParam addParamText(String name, String defaultValue, String description) {
		return paramList.addParamText(name, defaultValue, description);
	}
	
	/******************************************************************************************************
	 * Add a XRParam to the configuration. Does nothing if the input is null.
	 * 
	 * @param type of the param
	 * @param name of the param
	 * @param defaultValue for the param
	 * @param description of the param
	 * @return the created parameter
	 ******************************************************************************************************/
	public static XRParam addParamBoolean(String name, Boolean defaultValue, String description) {
		return paramList.addParamBoolean(name, defaultValue, description);
	}
	
	/******************************************************************************************************
	 * Add a XRParam to the configuration. Does nothing if the input is null.
	 * 
	 * @param type of the param
	 * @param name of the param
	 * @param defaultValue for the param
	 * @param description of the param
	 * @return the created parameter
	 ******************************************************************************************************/
	public static XRParam addParamNumber(String name, Number defaultValue, String description) {
		return paramList.addParamNumber(name, defaultValue, description);
	}
	
	/******************************************************************************************************
	 * Add a XRParam to the configuration. Does nothing if the input is null.
	 * 
	 * @param type of the param
	 * @param name of the param
	 * @param defaultValue for the param
	 * @param description of the param
	 * @return the created parameter
	 ******************************************************************************************************/
	public static XRParam addParamSelect(String name, String defaultValue, String description) {
		return paramList.addParamSelect(name, defaultValue, description);
	}
	
	/**********************************************************************************
	 * <b>Scope:</b> Global<br>
	 * 
	 * Returns the list of parameters.
	 * 
	 **********************************************************************************/
	public static XRParamList getParams() {
		return paramList;
	}
	
	/******************************************************************************************************
	 * Return the value of the parameter with the specified name, following these priorities:
	 * <ul>
	 *   <li><b>Value:&nbsp;</b>Value set with method XRParam.paramAsValue(value).</li>
	 *   <li><b>CLI Args:&nbsp;</b>Value set through command line with -D{paramName}={paramValue}</li>
	 *   <li><b>Env Variable:&nbsp;</b>Value set through environment variables using {paramName}</li>
	 *   <li><b>Default Value:&nbsp;</b>Value set as default using XRParam.defaultValue(value)</li>
	 *   <li><b>Null Value:&nbsp;</b>Instance of XRValue.newNull()</li>
	 * </ul>
	 * 
	 * @param paramName
	 * @return XRValue for the specified parameter
	 ******************************************************************************************************/
	public static XRValue paramAsValue(String paramName) {
		return paramList.value(paramName);
	}
	
	/******************************************************************************************************
	 * Return the value of the parameter with the specified name, following these priorities:
	 * <ul>
	 *   <li><b>Value:&nbsp;</b>Value set with method XRParam.paramAsValue(value).</li>
	 *   <li><b>CLI Args:&nbsp;</b>Value set through command line with -D{paramName}={paramValue}</li>
	 *   <li><b>Env Variable:&nbsp;</b>Value set through environment variables using {paramName}</li>
	 *   <li><b>Default Value:&nbsp;</b>Value set as default using XRParam.defaultValue(value)</li>
	 *   <li><b>Null Value:&nbsp;</b>Instance of XRValue.newNull()</li>
	 * </ul>
	 * 
	 * @param paramName
	 * @return value or null
	 ******************************************************************************************************/
	public static String paramAsString(String paramName) {
		return paramList.valueAsString(paramName);
	}
	
	/******************************************************************************************************
	 * Return the value of the parameter with the specified name, following these priorities:
	 * <ul>
	 *   <li><b>Value:&nbsp;</b>Value set with method XRParam.paramAsValue(value).</li>
	 *   <li><b>CLI Args:&nbsp;</b>Value set through command line with -D{paramName}={paramValue}</li>
	 *   <li><b>Env Variable:&nbsp;</b>Value set through environment variables using {paramName}</li>
	 *   <li><b>Default Value:&nbsp;</b>Value set as default using XRParam.defaultValue(value)</li>
	 *   <li><b>Null Value:&nbsp;</b>Instance of XRValue.newNull()</li>
	 * </ul>
	 * 
	 * @param paramName
	 * @return value or null
	 ******************************************************************************************************/
	public static ArrayList<String> paramAsStringArray(String paramName) {
		return paramList.valueAsStringArray(paramName);
	}

	/******************************************************************************************************
	 * Return the value of the parameter with the specified name, following these priorities:
	 * <ul>
	 *   <li><b>Value:&nbsp;</b>Value set with method XRParam.paramAsValue(value).</li>
	 *   <li><b>CLI Args:&nbsp;</b>Value set through command line with -D{paramName}={paramValue}</li>
	 *   <li><b>Env Variable:&nbsp;</b>Value set through environment variables using {paramName}</li>
	 *   <li><b>Default Value:&nbsp;</b>Value set as default using XRParam.defaultValue(value)</li>
	 *   <li><b>Null Value:&nbsp;</b>Instance of XRValue.newNull()</li>
	 * </ul>
	 * 
	 * @param paramName
	 * @return value or null
	 ******************************************************************************************************/
	public static Boolean paramAsBoolean(String paramName) {
		return paramList.valueAsBoolean(paramName);
	}
	
	/******************************************************************************************************
	 * Return the value of the parameter with the specified name, following these priorities:
	 * <ul>
	 *   <li><b>Value:&nbsp;</b>Value set with method XRParam.paramAsValue(value).</li>
	 *   <li><b>CLI Args:&nbsp;</b>Value set through command line with -D{paramName}={paramValue}</li>
	 *   <li><b>Env Variable:&nbsp;</b>Value set through environment variables using {paramName}</li>
	 *   <li><b>Default Value:&nbsp;</b>Value set as default using XRParam.defaultValue(value)</li>
	 *   <li><b>Null Value:&nbsp;</b>Instance of XRValue.newNull()</li>
	 * </ul>
	 * 
	 * @param paramName
	 * @return value or null
	 ******************************************************************************************************/
	public static Integer paramAsInt(String paramName) {
		return paramList.valueAsInt(paramName);
	}
	
	/******************************************************************************************************
	 * Return the value of the parameter with the specified name, following these priorities:
	 * <ul>
	 *   <li><b>Value:&nbsp;</b>Value set with method XRParam.paramAsValue(value).</li>
	 *   <li><b>CLI Args:&nbsp;</b>Value set through command line with -D{paramName}={paramValue}</li>
	 *   <li><b>Env Variable:&nbsp;</b>Value set through environment variables using {paramName}</li>
	 *   <li><b>Default Value:&nbsp;</b>Value set as default using XRParam.defaultValue(value)</li>
	 *   <li><b>Null Value:&nbsp;</b>Instance of XRValue.newNull()</li>
	 * </ul>
	 * 
	 * @param paramName
	 * @return value or null
	 ******************************************************************************************************/
	public static Long paramAsLong(String paramName) {
		return paramList.valueAsLong(paramName);
	}
	
	/******************************************************************************************************
	 * Return the value of the parameter with the specified name, following these priorities:
	 * <ul>
	 *   <li><b>Value:&nbsp;</b>Value set with method XRParam.paramAsValue(value).</li>
	 *   <li><b>CLI Args:&nbsp;</b>Value set through command line with -D{paramName}={paramValue}</li>
	 *   <li><b>Env Variable:&nbsp;</b>Value set through environment variables using {paramName}</li>
	 *   <li><b>Default Value:&nbsp;</b>Value set as default using XRParam.defaultValue(value)</li>
	 *   <li><b>Null Value:&nbsp;</b>Instance of XRValue.newNull()</li>
	 * </ul>
	 * 
	 * @param paramName
	 * @return value or null
	 ******************************************************************************************************/
	public static Float paramAsFloat(String paramName) {
		return paramList.valueAsFloat(paramName);
	}
	
	/******************************************************************************************************
	 * Return the value of the parameter with the specified name, following these priorities:
	 * <ul>
	 *   <li><b>Value:&nbsp;</b>Value set with method XRParam.paramAsValue(value).</li>
	 *   <li><b>CLI Args:&nbsp;</b>Value set through command line with -D{paramName}={paramValue}</li>
	 *   <li><b>Env Variable:&nbsp;</b>Value set through environment variables using {paramName}</li>
	 *   <li><b>Default Value:&nbsp;</b>Value set as default using XRParam.defaultValue(value)</li>
	 *   <li><b>Null Value:&nbsp;</b>Instance of XRValue.newNull()</li>
	 * </ul>
	 * 
	 * @param paramName
	 * @return value or null
	 ******************************************************************************************************/
	public static Double paramAsDouble(String paramName) {
		return paramList.valueAsDouble(paramName);
	}
	
	/******************************************************************************************************
	 * Return the value of the parameter with the specified name, following these priorities:
	 * <ul>
	 *   <li><b>Value:&nbsp;</b>Value set with method XRParam.paramAsValue(value).</li>
	 *   <li><b>CLI Args:&nbsp;</b>Value set through command line with -D{paramName}={paramValue}</li>
	 *   <li><b>Env Variable:&nbsp;</b>Value set through environment variables using {paramName}</li>
	 *   <li><b>Default Value:&nbsp;</b>Value set as default using XRParam.defaultValue(value)</li>
	 *   <li><b>Null Value:&nbsp;</b>Instance of XRValue.newNull()</li>
	 * </ul>
	 * 
	 * @param paramName
	 * @return value or null
	 ******************************************************************************************************/
	public static BigDecimal paramAsBigDecimal(String paramName) {
		return paramList.valueAsBigDecimal(paramName);
	}
	
	
	/******************************************************************************************************
	 * Return the value of the parameter with the specified name, following these priorities:
	 * <ul>
	 *   <li><b>Value:&nbsp;</b>Value set with method XRParam.paramAsValue(value).</li>
	 *   <li><b>CLI Args:&nbsp;</b>Value set through command line with -D{paramName}={paramValue}</li>
	 *   <li><b>Env Variable:&nbsp;</b>Value set through environment variables using {paramName}</li>
	 *   <li><b>Default Value:&nbsp;</b>Value set as default using XRParam.defaultValue(value)</li>
	 *   <li><b>Null Value:&nbsp;</b>Instance of XRValue.newNull()</li>
	 * </ul>
	 * 
	 * @param paramName
	 * @return value or null
	 ******************************************************************************************************/
	public static Number paramAsNumber(String paramName) {
		return paramList.valueAsNumber(paramName);
	}
	

	/******************************************************************************************************
	 * Return the value of the parameter with the specified name, following these priorities:
	 * <ul>
	 *   <li><b>Value:&nbsp;</b>Value set with method XRParam.paramAsValue(value).</li>
	 *   <li><b>CLI Args:&nbsp;</b>Value set through command line with -D{paramName}={paramValue}</li>
	 *   <li><b>Env Variable:&nbsp;</b>Value set through environment variables using {paramName}</li>
	 *   <li><b>Default Value:&nbsp;</b>Value set as default using XRParam.defaultValue(value)</li>
	 *   <li><b>Null Value:&nbsp;</b>Instance of XRValue.newNull()</li>
	 * </ul>
	 * 
	 * @param paramName
	 * @return value or null
	 ******************************************************************************************************/
	public static JsonObject paramAsJsonObject(String paramName) {
		return paramList.valueAsJsonObject(paramName);
	}
	
	/******************************************************************************************************
	 * Return the value of the parameter with the specified name, following these priorities:
	 * <ul>
	 *   <li><b>Value:&nbsp;</b>Value set with method XRParam.paramAsValue(value).</li>
	 *   <li><b>CLI Args:&nbsp;</b>Value set through command line with -D{paramName}={paramValue}</li>
	 *   <li><b>Env Variable:&nbsp;</b>Value set through environment variables using {paramName}</li>
	 *   <li><b>Default Value:&nbsp;</b>Value set as default using XRParam.defaultValue(value)</li>
	 *   <li><b>Null Value:&nbsp;</b>Instance of XRValue.newNull()</li>
	 * </ul>
	 * 
	 * @param paramName
	 * @return value or null
	 ******************************************************************************************************/
	public static JsonArray paramAsJsonArray(String paramName) {
		return paramList.valueAsJsonArray(paramName);
	}
	
	/******************************************************************************************************
	 * Return the value of the parameter with the specified name, following these priorities:
	 * <ul>
	 *   <li><b>Value:&nbsp;</b>Value set with method XRParam.paramAsValue(value).</li>
	 *   <li><b>CLI Args:&nbsp;</b>Value set through command line with -D{paramName}={paramValue}</li>
	 *   <li><b>Env Variable:&nbsp;</b>Value set through environment variables using {paramName}</li>
	 *   <li><b>Default Value:&nbsp;</b>Value set as default using XRParam.defaultValue(value)</li>
	 *   <li><b>Null Value:&nbsp;</b>Instance of XRValue.newNull()</li>
	 * </ul>
	 * 
	 * @param paramName
	 * @return value or null
	 ******************************************************************************************************/
	public static JsonElement paramAsJsonElement(String paramName) {
		return paramList.valueAsJsonElement(paramName);
	}
	
	
	
	/**********************************************************************************
	 * <b>Scope:</b> Global<br>
	 * 
	 * Checks if any agents have been defined.
	 * 
	 **********************************************************************************/
	public static boolean hasAgents() {
		return ( agentPool != null && agentPool.hasAgents() ) ;
	}
	
	/**********************************************************************************
	 * <b>Scope:</b> Global<br>
	 * 
	 * Get the agent pool.
	 * 
	 **********************************************************************************/
	public static PFRAgentPool getAgentPool() {
		return agentPool;
	}

	/**********************************************************************************
	 * <b>Scope:</b> Global<br>
	 * Set the agent pool that should be used for the load agents.
	 * 
	 **********************************************************************************/
	public static void setAgentPool(PFRAgentPool agentPool) {
		PFRConfig.agentPool = agentPool;
	}
	
	/**********************************************************************************
	 * <b>Scope:</b> Global<br>
	 * 
	 * Returns  the amount of agents that should be retrieved from the agent pool.
	 **********************************************************************************/
	public static int getAgentAmount() {
		return agentAmount;
	}

	/**********************************************************************************
	 * <b>Scope:</b> Global<br>
	 * Set the amount of agents that should be retrieved from the agent pool.
	 **********************************************************************************/
	public static void setAgentAmount(int agentAmount) {
		PFRConfig.agentAmount = agentAmount;
	}

	/**********************************************************************************
	 * <b>Scope:</b> Global<br>
	 * Returns the tags the agents should be filtered by.
	 **********************************************************************************/
	public static HashSet<String> getAgentTags() {
		return agentTags;
	}

	/**********************************************************************************
	 * <b>Scope:</b> Global<br>
	 * Set and override the tags the agents should be filtered by. An agent must have
	 * all tags in the list to be chosen from the agent pool. Tags are case-sensitive.
	 * The agent's hostname, port and "hostname:port" are automatically used as tags and 
	 * do not have to be specified seperately.
	 * 
	 * @param agentTags
	 **********************************************************************************/
	public static void setAgentTags(HashSet<String> agentTags) {
		PFRConfig.agentTags.clear();
		
		if(agentTags != null) {
			PFRConfig.agentTags.addAll(agentTags);
		}
		
	}
	
	/**********************************************************************************
	 * <b>Scope:</b> Global<br>
	 * Set and override the tags the agents should be filtered by. An agent must have
	 * all tags in the list to be chosen from the agent pool. Tags are case-sensitive.
	 * The agent's hostname, port and "hostname:port" are automatically used as tags and 
	 * do not have to be specified seperately.
	 * 
	 * @param agentTags
	 **********************************************************************************/
	public static void setAgentTags(ArrayList<String> agentTags) {
		PFRConfig.agentTags.clear();
		
		if(agentTags != null) {
			PFRConfig.agentTags.addAll(agentTags);
		}
	}
	
	/**********************************************************************************
	 * <b>Scope:</b> Global<br>
	 * Set and override the tags the agents should be filtered by. An agent must have
	 * all tags in the list to be chosen from the agent pool. Tags are case-sensitive.
	 * The agent's hostname, port and "hostname:port" are automatically used as tags and 
	 * do not have to be specified seperately.
	 * 
	 * @param agentTags
	 **********************************************************************************/
	public static void setAgentTags(String... agentTags) {
		PFRConfig.agentTags.clear();
		
		if(agentTags != null) {
			for(String tag : agentTags) {
				PFRConfig.agentTags.add(tag);
			}
		}
	}
	
	/**********************************************************************************
	 * <b>Scope:</b> Global<br>
	 * Adds one or more agent tags to the existing list of tags. 
	 * An agent must have all tags in the list to be chosen from the agent pool.
	 * Tags are case-sensitive.
	 * The agent's hostname, port and "hostname:port" are automatically used as tags and 
	 * do not have to be specified seperately.
	 * 
	 * @param agentTags
	 **********************************************************************************/
	public static void addAgentTags(String... agentTags) {
		if(agentTags != null) {
			for(String tag : agentTags) {
				PFRConfig.agentTags.add(tag);
			}
		}
	}
	
	/**********************************************************************************
	 * <b>Scope:</b> Global<br>
	 * 
	 * Checks if any data agents have been defined.
	 * 
	 **********************************************************************************/
	public static boolean hasDataAgent() {
		return ( dataAgentPool != null && dataAgentPool.hasAgents() ) ;
	}
	
	/**********************************************************************************
	 * <b>Scope:</b> Global<br>
	 * 
	 * Get the data agent pool.
	 * 
	 **********************************************************************************/
	public static PFRAgentPool getDataAgentPool() {
		return dataAgentPool;
	}

	/**********************************************************************************
	 * <b>Scope:</b> Global<br>
	 * 
	 * Set the data agent pool. Can be the same pool used for the load agents.
	 * Can be done by using tags to filter the data agents.
	 **********************************************************************************/
	public static void setDataAgentPool(PFRAgentPool dataAgentPool) {
		PFRConfig.dataAgentPool = dataAgentPool;
	}
	
	/**********************************************************************************
	 * <b>Scope:</b> Global<br>
	 * Get the tags for filtering the data agent.
	 **********************************************************************************/
	public static HashSet<String> getDataAgentTags() {
		return dataAgentTags;
	}

	/**********************************************************************************
	 * <b>Scope:</b> Global<br>
	 * Set and override the tags the agents should be filtered by. An agent must have
	 * all tags in the list to be chosen from the agent pool. Tags are case-sensitive.
	 * The agent's hostname, port and "hostname:port" are automatically used as tags and 
	 * do not have to be specified separately.
	 * 
	 * @param dataAgentTags
	 **********************************************************************************/
	public static void setDataAgentTags(HashSet<String> dataAgentTags) {
		PFRConfig.dataAgentTags.clear();
		
		if(dataAgentTags != null) {
			PFRConfig.dataAgentTags.addAll(dataAgentTags);
		}
		
	}
	
	/**********************************************************************************
	 * <b>Scope:</b> Global<br>
	 * Set and override the tags the agents should be filtered by. An agent must have
	 * all tags in the list to be chosen from the agent pool. Tags are case-sensitive.
	 * The agent's hostname, port and "hostname:port" are automatically used as tags and 
	 * do not have to be specified separately.
	 * 
	 * @param dataAgentTags
	 **********************************************************************************/
	public static void setDataAgentTags(ArrayList<String> dataAgentTags) {
		PFRConfig.dataAgentTags.clear();
		
		if(dataAgentTags != null) {
			PFRConfig.dataAgentTags.addAll(dataAgentTags);
		}
	}
	
	/**********************************************************************************
	 * <b>Scope:</b> Global<br>
	 * Set and override the tags the agents should be filtered by. An agent must have
	 * all tags in the list to be chosen from the agent pool. Tags are case-sensitive.
	 * The agent's hostname, port and "hostname:port" are automatically used as tags and 
	 * do not have to be specified separately.
	 * 
	 * @param dataAgentTags
	 **********************************************************************************/
	public static void setDataAgentTags(String... dataAgentTags) {
		PFRConfig.dataAgentTags.clear();
		
		if(dataAgentTags != null) {
			for(String tag : dataAgentTags) {
				PFRConfig.dataAgentTags.add(tag);
			}
		}
	}
	
	/**********************************************************************************
	 * <b>Scope:</b> Global<br>
	 * Adds one or more agent tags to the existing list of tags. 
	 * An agent must have all tags in the list to be chosen from the agent pool.
	 * Tags are case-sensitive.
	 * The agent's hostname, port and "hostname:port" are automatically used as tags and 
	 * do not have to be specified separately.
	 * 
	 * @param dataAgentTags
	 **********************************************************************************/
	public static void addDataAgentTags(String... dataAgentTags) {
		if(dataAgentTags != null) {
			for(String tag : dataAgentTags) {
				PFRConfig.agentTags.add(tag);
			}
		}
	}
	
	
	

}
