package app.adi.authorization.mapper;

import app.adi.authorization.dto.AccountDTO;
import app.adi.authorization.entity.AccountEntity;

public class AccountMapper {
	public static AccountDTO toAccountDTO(AccountEntity entity) {
		return AccountDTO.builder()
				.accountId(entity.getAccountId())
				.accountName(entity.getAccountName())
				.userId(entity.getUserId())
				.accountLocked(entity.isAccountLocked())
				.build();
	}
}
