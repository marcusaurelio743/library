package libraryapi.config;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

@Configuration
public class DataBaseConfiguration {
	@Value("${spring.datasource.url}")
	private String url;
	@Value("${spring.datasource.username}")
	private String username;
	@Value("${spring.datasource.password}")
	private String password;
	@Value("${spring.datasource.driver-class-name}")
	private String drive;
	
	/*@Bean
	public DataSource datasource() {
		DriverManagerDataSource ds = new DriverManagerDataSource();
		ds.setDriverClassName(drive);
		ds.setPassword(password);
		ds.setUrl(url);
		ds.setUsername(username);
		
		return ds;
	}*/
	
	@Bean
	public DataSource hikariDataSource() {
		HikariConfig config = new HikariConfig();
		config.setJdbcUrl(url);
		config.setUsername(username);
		config.setPassword(password);
		config.setDriverClassName(drive);
		
		config.setMaximumPoolSize(10);
		config.setMinimumIdle(1);
		config.setPoolName("library-db-Pool");
		config.setMaximumPoolSize(600000);//60mil ms
		config.setConnectionTimeout(100000);
		config.setConnectionTestQuery("select 1");
		
		return new HikariDataSource(config);
	}

}
