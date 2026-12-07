#include "../main.h"
#include "CNetwork.h"
#include <stdint.h>

const char* g_szServerNames[MAX_SERVERS] = {
	"FUSS RUSSIA | RED",
	"FUSS RUSSIA | TEST"
};

const CSetServer::CServerInstanceEncrypted g_sEncryptedAddresses[MAX_SERVERS] = {
	CSetServer::create(OBFUSCATE("5.181.187.57"), 430, 12, 8021, 1), // 0
	CSetServer::create(OBFUSCATE("5.181.187.57"), 430, 12, 8021, 1) // 1
};