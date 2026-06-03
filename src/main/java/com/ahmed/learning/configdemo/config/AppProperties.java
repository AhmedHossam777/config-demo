package com.ahmed.learning.configdemo.config;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.util.unit.DataSize;
import org.springframework.validation.annotation.Validated;

import java.time.Duration;
import java.util.List;
import java.util.Map;

@ConfigurationProperties(prefix = "app")
@Validated
public record AppProperties(
				@NotBlank String name,

				@NotBlank
				@Pattern(regexp = "\\d+\\.\\d+\\.\\d+", message = "version must be semantic (e.g. 1.2.3)")
				String version,

				@Min(1)
				@Max(10)
				Integer retryCount,

				@NotNull Duration timeout,

				@NotNull DataSize maxUploadSize,

				@NotEmpty
				List<@NotBlank String> allowedOrigins,

				Map<String, Boolean> featureFlags,

				@NotNull @Valid
				Security security,

				@NotNull @Valid
				Notifications notifications,

				@NotNull
				LogLevel logLevel
) {
	public enum LogLevel {TRACE, DEBUG, INFO, WARN, ERROR}

	public record Security(
					@NotBlank
					String jwtSecret,

					@Min(8) @Max(128)
					int passwordMinLength
	) {}

	public record Notifications(
					@NotNull @Valid
					Email email,

					@NotEmpty
					List<@NotBlank String> enabledChannels
	) {

		public record Email(
						@NotBlank
						String smtpHost,

						@Min(1) @Max(65535)
						int smtpPort,

						@NotBlank @jakarta.validation.constraints.Email
						String fromAddress
		) {}
	}
}
