package app.adi.compas.mapper;

import app.adi.compas.dto.AccountDTO;
import app.adi.compas.entity.AccountEntity;

public class AccountMapper {
	public static AccountDTO toAccountDTO(AccountEntity entity) {
		return AccountDTO.builder()
				.accountId(entity.getAccountId())
				.username(entity.getUsername())
				.userId(entity.getUserId())
				.accountLocked(entity.isAccountLocked())
				.build();
	}
}
