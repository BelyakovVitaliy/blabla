package com.ahold.technl.sandbox.exception;

public class DeliveryException extends RuntimeException {

	public DeliveryException(DeliveryExceptionCode code) {
		super(code.reason);
	}

	public enum DeliveryExceptionCode {
		D001("The invoice was not sent");

		private final String reason;

		DeliveryExceptionCode(String reason) {
			this.reason = reason;
		}
	}
}
